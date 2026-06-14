package com.sqx.modules.legacy.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.legacy.dao.LegacyChainDao;
import com.sqx.modules.legacy.dao.LegacyCodeDao;
import com.sqx.modules.legacy.entity.LegacyChain;
import com.sqx.modules.legacy.entity.LegacyCode;
import com.sqx.modules.legacy.service.ILegacyChainService;
import com.sqx.modules.legacy.vo.LegacyChainVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LegacyChainServiceImpl extends ServiceImpl<LegacyChainDao, LegacyChain> implements ILegacyChainService {

    @Autowired
    private LegacyCodeDao legacyCodeDao;

    @Override
    public List<LegacyChainVo> getChainByCode(String code) {
        List<LegacyChain> chainList = baseMapper.selectList(new QueryWrapper<LegacyChain>()
                .eq("code", code)
                .orderByDesc("sequence"));

        if (chainList == null || chainList.isEmpty()) {
            return new ArrayList<>();
        }

        return chainList.stream()
                .sorted(Comparator.comparingInt(LegacyChain::getSequence))
                .map(this::convertToVo)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result addChainRecord(Long goodId, String code, Long ownerUserId, String ownerNickname, Integer isAnonymous, String story, String message) {
        Integer maxSequence = 0;
        LegacyChain maxSeqRecord = baseMapper.selectOne(new QueryWrapper<LegacyChain>()
                .eq("code", code)
                .orderByDesc("sequence")
                .last("limit 1"));
        if (maxSeqRecord != null && maxSeqRecord.getSequence() != null) {
            maxSequence = maxSeqRecord.getSequence();
        }

        LegacyChain chain = new LegacyChain();
        chain.setGoodId(goodId);
        chain.setCode(code);
        chain.setOwnerUserId(ownerUserId);
        chain.setOwnerNickname(ownerNickname);
        chain.setIsAnonymous(isAnonymous != null ? isAnonymous : 0);
        chain.setStory(story);
        chain.setMessage(message);
        chain.setSequence(maxSequence + 1);
        chain.setUnlockTime(LocalDateTime.now());
        baseMapper.insert(chain);

        LegacyCode legacyCode = legacyCodeDao.selectOne(new QueryWrapper<LegacyCode>().eq("code", code));
        if (legacyCode != null) {
            legacyCode.setStory(story);
            legacyCode.setMessage(message);
            legacyCode.setUpdateTime(LocalDateTime.now());
            legacyCodeDao.updateById(legacyCode);
        }

        return Result.success().put("data", convertToVo(chain));
    }

    @Override
    public List<LegacyChainVo> getChainByGoodId(Long goodId) {
        List<LegacyChain> chainList = baseMapper.selectList(new QueryWrapper<LegacyChain>()
                .eq("good_id", goodId)
                .orderByAsc("sequence"));

        if (chainList == null || chainList.isEmpty()) {
            return new ArrayList<>();
        }

        return chainList.stream()
                .sorted(Comparator.comparingInt(LegacyChain::getSequence))
                .map(this::convertToVo)
                .collect(Collectors.toList());
    }

    private LegacyChainVo convertToVo(LegacyChain chain) {
        LegacyChainVo vo = new LegacyChainVo();
        vo.setId(chain.getId());
        vo.setSequence(chain.getSequence());
        vo.setStory(chain.getStory());
        vo.setMessage(chain.getMessage());
        vo.setUnlockTime(chain.getUnlockTime());
        vo.setIsAnonymous(chain.getIsAnonymous());
        if (chain.getIsAnonymous() != null && chain.getIsAnonymous() == 1) {
            vo.setOwnerNickname("匿名用户");
        } else {
            vo.setOwnerNickname(chain.getOwnerNickname());
        }
        return vo;
    }
}
