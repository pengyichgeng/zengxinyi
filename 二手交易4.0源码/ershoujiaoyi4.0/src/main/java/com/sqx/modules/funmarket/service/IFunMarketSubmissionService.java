package com.sqx.modules.funmarket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.entity.FunMarketSubmission;

public interface IFunMarketSubmissionService extends IService<FunMarketSubmission> {

    Result submitTreasure(Long userId, FunMarketSubmission submission);

    Result verifyByAI(Long submissionId);

    Result adminVerify(Long submissionId, Integer verifyStatus, String adminRemark);

    Result getSubmissionList(Integer page, Integer limit, Long treasureId, Long userId, Integer verifyStatus);

    Result getPendingQueue(Integer page, Integer limit);

    Result getMySubmissions(Integer page, Integer limit, Long userId);

    Result determinePrize(Long treasureId);

    Result getPriceCompare(String brandName, Integer page, Integer limit);
}
