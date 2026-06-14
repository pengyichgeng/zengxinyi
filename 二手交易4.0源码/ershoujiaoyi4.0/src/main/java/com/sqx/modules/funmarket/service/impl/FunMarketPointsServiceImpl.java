package com.sqx.modules.funmarket.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.dao.FunMarketPointsDao;
import com.sqx.modules.funmarket.dao.FunMarketPointsRecordDao;
import com.sqx.modules.funmarket.entity.FunMarketPoints;
import com.sqx.modules.funmarket.entity.FunMarketPointsRecord;
import com.sqx.modules.funmarket.service.IFunMarketPointsService;
import com.sqx.modules.funmarket.vo.PointsRankVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FunMarketPointsServiceImpl extends ServiceImpl<FunMarketPointsDao, FunMarketPoints> implements IFunMarketPointsService {

    private static final String POINTS_SOURCE_PREFIX = "宝藏比价-";

    private static String buildPointsSource(String productName, Integer prizeLevel) {
        String source = POINTS_SOURCE_PREFIX + productName;
        if (prizeLevel != null) {
            switch (prizeLevel) {
                case 1: source += "-一等奖"; break;
                case 2: source += "-二等奖"; break;
                case 3: source += "-三等奖"; break;
            }
        }
        return source;
    }

    @Override
    public Result getMyPoints(Long userId) {
        FunMarketPoints points = getOrCreatePoints(userId);
        Map<String, Object> data = new HashMap<>();
        data.put("balance", points.getBalance());
        data.put("totalEarned", points.getTotalEarned());
        data.put("userId", points.getUserId());
        return Result.success().put("data", data);
    }

    @Override
    public Result getPointsRecords(Integer page, Integer limit, Long userId) {
        Page<FunMarketPointsRecord> pages = new Page<>(page, limit);
        IPage<FunMarketPointsRecord> result = pointsRecordDao.selectPointsRecordPage(pages, userId);
        return Result.success().put("data", result);
    }

    @Override
    public synchronized Result awardPoints(Long userId, String source, Integer points, Integer prizeLevel, Long submissionId) {
        if (points == null || points <= 0) {
            return Result.error("积分必须大于0");
        }

        FunMarketPoints pointsEntity = getOrCreatePoints(userId);
        pointsEntity.setBalance(pointsEntity.getBalance() + points);
        pointsEntity.setTotalEarned(pointsEntity.getTotalEarned() + points);
        pointsEntity.setUpdateTime(LocalDateTime.now());
        baseMapper.updateById(pointsEntity);

        FunMarketPointsRecord record = new FunMarketPointsRecord();
        record.setUserId(userId);
        record.setSource(source);
        record.setPointsChange(points);
        record.setPointsAfter(pointsEntity.getBalance());
        record.setPrizeLevel(prizeLevel);
        record.setSubmissionId(submissionId);
        record.setCreateTime(LocalDateTime.now());
        pointsRecordDao.insert(record);

        return Result.success("积分发放成功");
    }

    @Override
    public Result getRankList(Integer page, Integer limit, String type, Long currentUserId) {
        int pageSize = (limit != null && limit > 0 && limit <= 50) ? limit : 50;
        Page<PointsRankVo> pages = new Page<>(page != null ? page : 1, pageSize);

        IPage<PointsRankVo> rankPage = baseMapper.selectRankList(pages, type);
        List<PointsRankVo> rankList = rankPage.getRecords();
        if (rankList != null) {
            for (int i = 0; i < rankList.size(); i++) {
                int rank = (page != null && page > 1) ? (page - 1) * pageSize + i + 1 : i + 1;
                rankList.get(i).setRank(rank);
            }
        }

        Map<String, Object> resultData = new HashMap<>();
        resultData.put("list", rankPage.getRecords());
        resultData.put("total", rankPage.getTotal());

        if (currentUserId != null) {
            FunMarketPoints myPoints = getOrCreatePoints(currentUserId);
            LambdaQueryWrapper<FunMarketPoints> countWrapper = new LambdaQueryWrapper<>();
            if (myPoints.getBalance() != null && myPoints.getBalance() > 0) {
                countWrapper.gt(FunMarketPoints::getBalance, myPoints.getBalance())
                        .or(w -> w.eq(FunMarketPoints::getBalance, myPoints.getBalance())
                                .lt(FunMarketPoints::getUpdateTime, myPoints.getUpdateTime()));
                long myRank = baseMapper.selectCount(countWrapper) + 1;
                resultData.put("myRank", myRank);
                resultData.put("myBalance", myPoints.getBalance());
            } else {
                resultData.put("myRank", 0);
                resultData.put("myBalance", 0);
            }
        }

        return Result.success().put("data", resultData);
    }

    private FunMarketPoints getOrCreatePoints(Long userId) {
        FunMarketPoints points = baseMapper.selectOne(new LambdaQueryWrapper<FunMarketPoints>()
                .eq(FunMarketPoints::getUserId, userId));
        if (points == null) {
            points = new FunMarketPoints();
            points.setUserId(userId);
            points.setBalance(0);
            points.setTotalEarned(0);
            points.setCreateTime(LocalDateTime.now());
            points.setUpdateTime(LocalDateTime.now());
            baseMapper.insert(points);
        }
        return points;
    }
}
