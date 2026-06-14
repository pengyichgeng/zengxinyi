package com.sqx.modules.funmarket.service;

import com.sqx.modules.funmarket.entity.FunMarketSubmission;

/**
 * AI验证服务接口
 * 用于趣超市模块的图片/多模态验证，判断用户提交的图片是否符合要求
 * 当前使用百度AI内容审核，后续可替换为真实多模态API
 */
public interface IAiVerificationService {

    /**
     * 审核用户提交的宝藏图片
     * @param submission 用户提交记录（含图片URL等）
     * @return AiVerifyResult 审核结果
     */
    AiVerifyResult verifySubmission(FunMarketSubmission submission);

    /**
     * AI验证结果
     */
    class AiVerifyResult {
        /** 审核状态 1通过 0存疑 2拒绝 */
        private int status;
        /** 置信度 0.00~1.00 */
        private java.math.BigDecimal confidence;
        /** 审核结果详情JSON */
        private String resultJson;
        /** 审核原因 */
        private String reason;

        public AiVerifyResult(int status, java.math.BigDecimal confidence, String resultJson, String reason) {
            this.status = status;
            this.confidence = confidence;
            this.resultJson = resultJson;
            this.reason = reason;
        }

        public int getStatus() { return status; }
        public java.math.BigDecimal getConfidence() { return confidence; }
        public String getResultJson() { return resultJson; }
        public String getReason() { return reason; }
    }
}