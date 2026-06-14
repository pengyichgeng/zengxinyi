package com.sqx.modules.funmarket.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.dao.FunMarketSubmissionDao;
import com.sqx.modules.funmarket.dao.FunMarketTreasureDao;
import com.sqx.modules.funmarket.entity.FunMarketSubmission;
import com.sqx.modules.funmarket.entity.FunMarketTreasure;
import com.sqx.modules.funmarket.service.IFunMarketTreasureService;
import com.sqx.modules.funmarket.vo.TreasureVo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class FunMarketTreasureServiceImpl extends ServiceImpl<FunMarketTreasureDao, FunMarketTreasure> implements IFunMarketTreasureService {

    @Autowired
    private FunMarketSubmissionDao submissionDao;

    @Override
    public Result getTreasureList(Integer page, Integer limit, Integer status) {
        Page<FunMarketTreasure> pages = new Page<>(page, limit);
        LambdaQueryWrapper<FunMarketTreasure> wrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            wrapper.eq(FunMarketTreasure::getStatus, status);
        }
        wrapper.orderByDesc(FunMarketTreasure::getCreateTime);
        IPage<FunMarketTreasure> result = baseMapper.selectPage(pages, wrapper);
        return Result.success().put("data", result);
    }

    @Override
    public Result getTreasureById(Long treasureId) {
        FunMarketTreasure treasure = baseMapper.selectById(treasureId);
        if (treasure == null) {
            return Result.error("宝藏不存在");
        }
        TreasureVo vo = new TreasureVo();
        BeanUtils.copyProperties(treasure, vo);

        Long totalCount = submissionDao.selectCount(new LambdaQueryWrapper<FunMarketSubmission>()
                .eq(FunMarketSubmission::getTreasureId, treasureId));
        vo.setParticipantCount(totalCount.intValue());

        Long firstCount = submissionDao.selectCount(new LambdaQueryWrapper<FunMarketSubmission>()
                .eq(FunMarketSubmission::getTreasureId, treasureId)
                .eq(FunMarketSubmission::getPrizeLevel, 1));
        Long secondCount = submissionDao.selectCount(new LambdaQueryWrapper<FunMarketSubmission>()
                .eq(FunMarketSubmission::getTreasureId, treasureId)
                .eq(FunMarketSubmission::getPrizeLevel, 2));
        Long thirdCount = submissionDao.selectCount(new LambdaQueryWrapper<FunMarketSubmission>()
                .eq(FunMarketSubmission::getTreasureId, treasureId)
                .eq(FunMarketSubmission::getPrizeLevel, 3));

        Integer firstRemain = (treasure.getFirstPrizeCount() != null) ? Math.max(0, treasure.getFirstPrizeCount() - firstCount.intValue()) : 0;
        Integer secondRemain = (treasure.getSecondPrizeCount() != null) ? Math.max(0, treasure.getSecondPrizeCount() - secondCount.intValue()) : 0;
        Integer thirdRemain = (treasure.getThirdPrizeCount() != null) ? Math.max(0, treasure.getThirdPrizeCount() - thirdCount.intValue()) : 0;
        vo.setFirstPrizeRemain(firstRemain);
        vo.setSecondPrizeRemain(secondRemain);
        vo.setThirdPrizeRemain(thirdRemain);

        return Result.success().put("data", vo);
    }

    @Override
    public Result saveTreasure(FunMarketTreasure treasure) {
        treasure.setCreateTime(LocalDateTime.now());
        treasure.setUpdateTime(LocalDateTime.now());
        if (treasure.getStatus() == null) {
            treasure.setStatus(2);
        }
        baseMapper.insert(treasure);
        return Result.success("新增成功");
    }

    @Override
    public Result updateTreasure(FunMarketTreasure treasure) {
        treasure.setUpdateTime(LocalDateTime.now());
        baseMapper.updateById(treasure);
        return Result.success("更新成功");
    }

    @Override
    public Result deleteTreasure(Long treasureId) {
        baseMapper.deleteById(treasureId);
        return Result.success("删除成功");
    }

    @Override
    public Result getActiveTreasureList(Integer page, Integer limit) {
        return getTreasureList(page, limit, 1);
    }
}
