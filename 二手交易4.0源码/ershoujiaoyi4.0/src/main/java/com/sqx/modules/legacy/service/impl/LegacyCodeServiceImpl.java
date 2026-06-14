package com.sqx.modules.legacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.goods.dao.GoodsDao;
import com.sqx.modules.goods.entity.Goods;
import com.sqx.modules.legacy.dao.LegacyCodeDao;
import com.sqx.modules.legacy.dao.LegacyChainDao;
import com.sqx.modules.legacy.dao.LegacyUnlockRecordDao;
import com.sqx.modules.legacy.entity.LegacyChain;
import com.sqx.modules.legacy.entity.LegacyCode;
import com.sqx.modules.legacy.entity.LegacyUnlockRecord;
import com.sqx.modules.legacy.service.ILegacyChainService;
import com.sqx.modules.legacy.service.ILegacyCodeService;
import com.sqx.modules.legacy.vo.LegacyChainVo;
import com.sqx.modules.legacy.vo.LegacyCodeVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class LegacyCodeServiceImpl extends ServiceImpl<LegacyCodeDao, LegacyCode> implements ILegacyCodeService {

    @Autowired
    private LegacyChainDao legacyChainDao;

    @Autowired
    private LegacyUnlockRecordDao legacyUnlockRecordDao;

    @Autowired
    private ILegacyChainService legacyChainService;

    @Autowired
    private UserService userService;

    @Autowired
    private GoodsDao goodsDao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result generateCode(Long goodId, Long userId, String story, String message) {
        LegacyCode existCode = baseMapper.selectOne(new QueryWrapper<LegacyCode>().eq("good_id", goodId));
        if (existCode != null) {
            return Result.error("该商品已生成过传承码");
        }

        // 生成唯一码，如果冲突则重试（最多3次）
        String code = null;
        for (int retry = 0; retry < 3; retry++) {
            code = generateShortCode(userId, goodId);
            LegacyCode conflict = baseMapper.selectOne(new QueryWrapper<LegacyCode>().eq("code", code));
            if (conflict == null) {
                break;
            }
            code = null;
        }
        if (code == null) {
            // 极端冲突情况，用UUID直接生成更长但更唯一的码
            code = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
        }

        LegacyCode legacyCode = new LegacyCode();
        legacyCode.setGoodId(goodId);
        legacyCode.setUserId(userId);
        legacyCode.setCode(code);
        legacyCode.setStory(story);
        legacyCode.setMessage(message);
        legacyCode.setCreateTime(LocalDateTime.now());
        legacyCode.setUpdateTime(LocalDateTime.now());
        try {
            baseMapper.insert(legacyCode);
        } catch (DuplicateKeyException e) {
            // 唯一索引冲突时的最终兜底
            code = UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
            legacyCode.setCode(code);
            baseMapper.insert(legacyCode);
        }

        UserEntity user = userService.selectUserById(userId);
        String nickname = user != null ? user.getUserName() : "匿名用户";

        LegacyChain chain = new LegacyChain();
        chain.setGoodId(goodId);
        chain.setCode(code);
        chain.setOwnerUserId(userId);
        chain.setOwnerNickname(nickname);
        chain.setIsAnonymous(0);
        chain.setStory(story);
        chain.setMessage(message);
        chain.setSequence(1);
        chain.setUnlockTime(LocalDateTime.now());
        legacyChainDao.insert(chain);

        return Result.success().put("data", legacyCode);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result updateStory(Long id, String story, String message, Long userId) {
        LegacyCode legacyCode = baseMapper.selectById(id);
        if (legacyCode == null) {
            return Result.error("传承码不存在");
        }
        if (!legacyCode.getUserId().equals(userId)) {
            return Result.error("只能编辑自己的传承故事");
        }
        legacyCode.setStory(story);
        legacyCode.setMessage(message);
        legacyCode.setUpdateTime(LocalDateTime.now());
        baseMapper.updateById(legacyCode);

        LegacyChain firstChain = legacyChainDao.selectOne(new QueryWrapper<LegacyChain>()
                .eq("code", legacyCode.getCode())
                .eq("sequence", 1));
        if (firstChain != null) {
            firstChain.setStory(story);
            firstChain.setMessage(message);
            legacyChainDao.updateById(firstChain);
        }

        return Result.success().put("data", legacyCode);
    }

    @Override
    public Result getCodeByGoodId(Long goodId) {
        LegacyCode legacyCode = baseMapper.selectOne(new QueryWrapper<LegacyCode>().eq("good_id", goodId));
        if (legacyCode == null) {
            return Result.error("该商品暂无传承码");
        }
        return buildCodeResult(legacyCode);
    }

    @Override
    public Result getCodeByCode(String code) {
        LegacyCode legacyCode = baseMapper.selectOne(new QueryWrapper<LegacyCode>().eq("code", code));
        if (legacyCode == null) {
            return Result.error("传承码不存在");
        }
        return buildCodeResult(legacyCode);
    }

    @Override
    public Result recoverCode(Long goodId, Long userId) {
        LegacyCode legacyCode = baseMapper.selectOne(new QueryWrapper<LegacyCode>()
                .eq("good_id", goodId)
                .eq("user_id", userId));
        if (legacyCode == null) {
            return Result.error("未找到该商品的传承码");
        }
        return Result.success().put("data", legacyCode.getCode());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result unlockCode(String code, Long userId) {
        LegacyCode legacyCode = baseMapper.selectOne(new QueryWrapper<LegacyCode>().eq("code", code));
        if (legacyCode == null) {
            recordFailedAttempt(userId, code);
            return Result.error("传承码不存在");
        }

        // 全局限流：同一用户10分钟内最多尝试10次（不限code）
        Result globalLockCheck = isGloballyLocked(userId);
        if ((int) globalLockCheck.get("code") != 0) {
            return globalLockCheck;
        }

        Result lockCheck = isLocked(userId, code);
        if ((int) lockCheck.get("code") != 0) {
            return lockCheck;
        }

        Integer existCount = legacyUnlockRecordDao.selectCount(new QueryWrapper<LegacyUnlockRecord>()
                .eq("user_id", userId)
                .eq("code", code));
        existCount = existCount != null ? existCount : 0;

        if (existCount > 0) {
            legacyUnlockRecordDao.delete(new QueryWrapper<LegacyUnlockRecord>()
                    .eq("user_id", userId)
                    .eq("code", code));
        }

        LegacyUnlockRecord record = new LegacyUnlockRecord();
        record.setUserId(userId);
        record.setCode(code);
        record.setUnlockTime(LocalDateTime.now());
        legacyUnlockRecordDao.insert(record);

        return buildCodeResult(legacyCode);
    }

    @Override
    public Result isLocked(Long userId, String code) {
        List<LegacyUnlockRecord> records = legacyUnlockRecordDao.selectList(new QueryWrapper<LegacyUnlockRecord>()
                .eq("user_id", userId)
                .eq("code", code)
                .orderByDesc("unlock_time"));
        if (records == null || records.isEmpty()) {
            return Result.success().put("locked", false);
        }

        LocalDateTime tenMinutesAgo = LocalDateTime.now().minusMinutes(10);
        long recentCount = records.stream()
                .filter(r -> r.getUnlockTime() != null && r.getUnlockTime().isAfter(tenMinutesAgo))
                .limit(5)
                .count();

        if (recentCount >= 5) {
            LocalDateTime latestTime = records.get(0).getUnlockTime();
            long secondsPassed = java.time.Duration.between(latestTime, LocalDateTime.now()).getSeconds();
            long remainingSeconds = 600 - secondsPassed;
            if (remainingSeconds < 0) {
                remainingSeconds = 0;
            }
            long remainingMinutes = remainingSeconds / 60 + (remainingSeconds % 60 > 0 ? 1 : 0);
            return Result.error("操作过于频繁，请在" + remainingMinutes + "分钟后重试");
        }

        return Result.success().put("locked", false);
    }

    /**
     * 全局限流：同一用户所有code合计10分钟内最多10次尝试
     */
    private Result isGloballyLocked(Long userId) {
        LocalDateTime tenMinutesAgo = LocalDateTime.now().minusMinutes(10);
        Long totalAttempts = legacyUnlockRecordDao.selectCount(new QueryWrapper<LegacyUnlockRecord>()
                .eq("user_id", userId)
                .ge("unlock_time", tenMinutesAgo));

        totalAttempts = totalAttempts != null ? totalAttempts : 0L;
        if (totalAttempts >= 10) {
            return Result.error("操作过于频繁，请稍后再试");
        }
        return Result.success().put("locked", false);
    }

    private Result buildCodeResult(LegacyCode legacyCode) {
        LegacyCodeVo vo = new LegacyCodeVo();
        BeanUtils.copyProperties(legacyCode, vo);

        UserEntity user = userService.selectUserById(legacyCode.getUserId());
        if (user != null) {
            vo.setOwnerNickname(user.getUserName());
        }

        Goods goods = goodsDao.selectById(legacyCode.getGoodId());
        if (goods != null) {
            vo.setGoodName(goods.getGoodTitle());
            vo.setCoverImg(goods.getCoverImg());
        }

        List<LegacyChainVo> allChainList = legacyChainService.getChainByCode(legacyCode.getCode());
        int totalSize = allChainList != null ? allChainList.size() : 0;
        int showLimit = 5;
        if (totalSize > showLimit) {
            vo.setChainList(allChainList.subList(totalSize - showLimit, totalSize));
            vo.setCollapsedCount(totalSize - showLimit);
        } else {
            vo.setChainList(allChainList);
            vo.setCollapsedCount(0);
        }

        return Result.success().put("data", vo);
    }

    private void recordFailedAttempt(Long userId, String code) {
        LegacyUnlockRecord record = new LegacyUnlockRecord();
        record.setUserId(userId);
        record.setCode(code);
        record.setUnlockTime(LocalDateTime.now());
        legacyUnlockRecordDao.insert(record);
    }

    private String generateShortCode(Long userId, Long goodId) {
        String raw = UUID.randomUUID().toString() + userId + goodId + System.currentTimeMillis();
        String md5 = DigestUtils.md5DigestAsHex(raw.getBytes(StandardCharsets.UTF_8));
        String filtered = md5.toUpperCase().replaceAll("[01]", "");
        while (filtered.length() < 8) {
            raw = UUID.randomUUID().toString() + System.nanoTime();
            md5 = DigestUtils.md5DigestAsHex(raw.getBytes(StandardCharsets.UTF_8));
            filtered += md5.toUpperCase().replaceAll("[01]", "");
        }
        return filtered.substring(0, 8);
    }
}
