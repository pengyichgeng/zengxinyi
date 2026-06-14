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
import com.sqx.modules.funmarket.service.IAiVerificationService;
import com.sqx.modules.funmarket.service.IFunMarketPointsService;
import com.sqx.modules.funmarket.service.IFunMarketSubmissionService;
import com.sqx.modules.funmarket.vo.PriceCompareVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional(rollbackFor = Exception.class)
public class FunMarketSubmissionServiceImpl extends ServiceImpl<FunMarketSubmissionDao, FunMarketSubmission> implements IFunMarketSubmissionService {

    @Autowired
    private FunMarketTreasureDao treasureDao;

    @Autowired
    private IFunMarketPointsService pointsService;

    @Autowired
    private IAiVerificationService aiVerificationService;

    @Override
    public Result submitTreasure(Long userId, FunMarketSubmission submission) {
        FunMarketTreasure treasure = treasureDao.selectById(submission.getTreasureId());
        if (treasure == null) {
            return Result.error("宝藏不存在");
        }
        if (treasure.getStatus() == null || treasure.getStatus() != 1) {
            return Result.error("该宝藏活动未在进行中");
        }
        LocalDateTime now = LocalDateTime.now();
        if (treasure.getStartTime() != null && now.isBefore(treasure.getStartTime())) {
            return Result.error("该宝藏活动尚未开始");
        }
        if (treasure.getEndTime() != null && now.isAfter(treasure.getEndTime())) {
            return Result.error("该宝藏活动已结束");
        }

        Long count = baseMapper.selectCount(new LambdaQueryWrapper<FunMarketSubmission>()
                .eq(FunMarketSubmission::getTreasureId, submission.getTreasureId())
                .eq(FunMarketSubmission::getUserId, userId)
                .and(w -> w.eq(FunMarketSubmission::getVerifyStatus, 0)
                        .or().eq(FunMarketSubmission::getVerifyStatus, 1)));
        if (count > 0) {
            return Result.error("您已提交过该宝藏，请勿重复提交");
        }

        submission.setUserId(userId);
        submission.setVerifyStatus(0);
        submission.setCreateTime(now);
        submission.setUpdateTime(now);
        baseMapper.insert(submission);

        verifyByAI(submission.getSubmissionId());

        return Result.success("提交成功").put("data", submission);
    }

    @Override
    public Result verifyByAI(Long submissionId) {
        FunMarketSubmission submission = baseMapper.selectById(submissionId);
        if (submission == null) {
            return Result.error("提交记录不存在");
        }

        // 调用真实AI验证服务（替代原有的 Random 模拟）
        IAiVerificationService.AiVerifyResult result = aiVerificationService.verifySubmission(submission);
        submission.setAiConfidence(result.getConfidence());
        submission.setUpdateTime(LocalDateTime.now());

        if (result.getStatus() == 1) {
            submission.setVerifyStatus(1);
            submission.setAiResult(result.getResultJson());
            submission.setAiReason(result.getReason());
            baseMapper.updateById(submission);
            determinePrize(submission.getTreasureId());
        } else if (result.getStatus() == 0) {
            submission.setVerifyStatus(0);
            submission.setAiResult(result.getResultJson());
            submission.setAiReason(result.getReason());
            baseMapper.updateById(submission);
        } else {
            submission.setVerifyStatus(2);
            submission.setAiResult(result.getResultJson());
            submission.setAiReason(result.getReason());
            baseMapper.updateById(submission);
        }

        return Result.success().put("data", submission);
    }

    @Override
    public Result adminVerify(Long submissionId, Integer verifyStatus, String adminRemark) {
        FunMarketSubmission submission = baseMapper.selectById(submissionId);
        if (submission == null) {
            return Result.error("提交记录不存在");
        }

        submission.setVerifyStatus(verifyStatus);
        submission.setAdminRemark(adminRemark);
        submission.setUpdateTime(LocalDateTime.now());
        baseMapper.updateById(submission);

        if (verifyStatus == 1) {
            determinePrize(submission.getTreasureId());
        }

        return Result.success("审核完成");
    }

    @Override
    public Result getSubmissionList(Integer page, Integer limit, Long treasureId, Long userId, Integer verifyStatus) {
        Page<FunMarketSubmission> pages = new Page<>(page, limit);
        IPage<FunMarketSubmission> result = baseMapper.selectSubmissionList(pages, treasureId, userId, verifyStatus);
        return Result.success().put("data", result);
    }

    @Override
    public Result getPendingQueue(Integer page, Integer limit) {
        return getSubmissionList(page, limit, null, null, 0);
    }

    @Override
    public Result getMySubmissions(Integer page, Integer limit, Long userId) {
        return getSubmissionList(page, limit, null, userId, null);
    }

    @Override
    public synchronized Result determinePrize(Long treasureId) {
        FunMarketTreasure treasure = treasureDao.selectById(treasureId);
        if (treasure == null) {
            return Result.error("宝藏不存在");
        }

        List<FunMarketSubmission> approvedList = baseMapper.selectApprovedByTreasureId(treasureId);
        if (approvedList == null || approvedList.isEmpty()) {
            return Result.success("暂无通过审核的提交");
        }

        int firstCount = treasure.getFirstPrizeCount() != null ? treasure.getFirstPrizeCount() : 0;
        int secondCount = treasure.getSecondPrizeCount() != null ? treasure.getSecondPrizeCount() : 0;
        int thirdCount = treasure.getThirdPrizeCount() != null ? treasure.getThirdPrizeCount() : 0;

        Integer firstPoints = treasure.getFirstPrizePoints() != null ? treasure.getFirstPrizePoints() : 0;
        Integer secondPoints = treasure.getSecondPrizePoints() != null ? treasure.getSecondPrizePoints() : 0;
        Integer thirdPoints = treasure.getThirdPrizePoints() != null ? treasure.getThirdPrizePoints() : 0;

        for (int i = 0; i < approvedList.size(); i++) {
            FunMarketSubmission sub = approvedList.get(i);
            Integer prizeLevel = null;
            Integer points = 0;
            String source = FunMarketPointsServiceImpl.POINTS_SOURCE_PREFIX + treasure.getProductName();

            if (i < firstCount) {
                prizeLevel = 1;
                points = firstPoints;
                source += "-一等奖";
            } else if (i < firstCount + secondCount) {
                prizeLevel = 2;
                points = secondPoints;
                source += "-二等奖";
            } else if (i < firstCount + secondCount + thirdCount) {
                prizeLevel = 3;
                points = thirdPoints;
                source += "-三等奖";
            }

            if (prizeLevel != null && !prizeLevel.equals(sub.getPrizeLevel())) {
                sub.setPrizeLevel(prizeLevel);
                sub.setPointsAwarded(points);
                sub.setUpdateTime(LocalDateTime.now());
                baseMapper.updateById(sub);

                pointsService.awardPoints(sub.getUserId(), source, points, prizeLevel, sub.getSubmissionId());
            }
        }

        return Result.success("奖项判定完成");
    }

    @Override
    public Result getPriceCompare(String brandName, Integer page, Integer limit) {
        List<PriceCompareVo.SupermarketPrice> priceList = baseMapper.selectPriceCompareByBrand(brandName);
        return Result.success().put("data", priceList);
    }
}
