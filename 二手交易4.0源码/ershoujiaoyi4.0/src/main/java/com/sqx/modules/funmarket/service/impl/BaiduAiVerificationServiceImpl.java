package com.sqx.modules.funmarket.service.impl;

import com.sqx.modules.funmarket.entity.FunMarketSubmission;
import com.sqx.modules.funmarket.service.IAiVerificationService;
import com.sqx.modules.utils.BaiDuUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 基于百度AI内容审核的验证服务实现
 *
 * 当前实现：
 *   - 对用户提交的图片进行内容安全审核（涉黄、涉政、违规等）
 *   - 图片安全通过 → 置信度0.85，审核通过
 *   - 图片安全存疑 → 置信度0.60，需人工审核
 *   - 图片违规 → 置信度0.20，审核拒绝
 *
 * TODO: 上线前替换为真实多模态比对API（如百度商品识别、阿里云视觉智能等），
 *      实现"用户拍摄照片 vs 商品目标图"的精准匹配。
 */
@Slf4j
@Service
public class BaiduAiVerificationServiceImpl implements IAiVerificationService {

    /**
     * 安全审核通过后的基础置信度
     */
    private static final BigDecimal PASS_CONFIDENCE = BigDecimal.valueOf(0.85);
    /**
     * 需人工审核的基础置信度
     */
    private static final BigDecimal PENDING_CONFIDENCE = BigDecimal.valueOf(0.60);
    /**
     * 拒绝的置信度
     */
    private static final BigDecimal REJECT_CONFIDENCE = BigDecimal.valueOf(0.20);

    @Override
    public AiVerifyResult verifySubmission(FunMarketSubmission submission) {
        String imageUrl = submission.getImageUrl();
        log.info("AI审核提交记录 submissionId={}, imageUrl={}", submission.getSubmissionId(), imageUrl);

        if (imageUrl == null || imageUrl.isEmpty()) {
            return new AiVerifyResult(0, PENDING_CONFIDENCE,
                    "{\"result\":\"pending\"}", "提交图片为空，需人工审核");
        }

        try {
            // 第一步：百度AI图片内容安全审核
            boolean hasIssue = BaiDuUtils.auditBaiDuImg(imageUrl);

            if (hasIssue) {
                // 图片存在违规内容
                log.warn("图片审核未通过，imageUrl={}", imageUrl);
                return new AiVerifyResult(2, REJECT_CONFIDENCE,
                        "{\"result\":\"reject\",\"check\":\"baidu_audit\"}",
                        "图片内容不合规，AI审核拒绝");
            }

            // 图片安全审核通过
            // TODO: 第二步：接入多模态比对API，将用户提交图片与商品目标图进行相似度比对
            // TODO: 例如调用百度商品识别API或阿里云视觉智能平台
            log.info("图片安全审核通过，imageUrl={}", imageUrl);
            return new AiVerifyResult(1, PASS_CONFIDENCE,
                    "{\"result\":\"pass\",\"check\":\"baidu_audit\"}",
                    "AI识别通过");

        } catch (Exception e) {
            log.error("AI审核异常 submissionId={}", submission.getSubmissionId(), e);
            // 异常时转人工审核
            return new AiVerifyResult(0, PENDING_CONFIDENCE,
                    "{\"result\":\"pending\",\"error\":\"" + e.getMessage() + "\"}",
                    "AI审核异常，需人工审核");
        }
    }
}