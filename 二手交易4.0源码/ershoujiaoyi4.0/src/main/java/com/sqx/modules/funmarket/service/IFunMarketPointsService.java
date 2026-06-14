package com.sqx.modules.funmarket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.entity.FunMarketPoints;

public interface IFunMarketPointsService extends IService<FunMarketPoints> {

    Result getMyPoints(Long userId);

    Result getPointsRecords(Integer page, Integer limit, Long userId);

    Result awardPoints(Long userId, String source, Integer points, Integer prizeLevel, Long submissionId);

    Result getRankList(Integer page, Integer limit, String type, Long currentUserId);
}
