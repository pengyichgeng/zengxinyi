package com.sqx.modules.legacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.legacy.entity.LegacyCode;

public interface ILegacyCodeService extends IService<LegacyCode> {

    /**
     * 生成传承码
     */
    Result generateCode(Long goodId, Long userId, String story, String message);

    /**
     * 编辑故事
     */
    Result updateStory(Long id, String story, String message, Long userId);

    /**
     * 通过商品id获取传承码信息
     */
    Result getCodeByGoodId(Long goodId);

    /**
     * 通过传承码获取故事（含完整传承链）
     */
    Result getCodeByCode(String code);

    /**
     * 找回传承码
     */
    Result recoverCode(Long goodId, Long userId);

    /**
     * 输入传承码解锁
     */
    Result unlockCode(String code, Long userId);

    /**
     * 检查是否被锁定
     */
    Result isLocked(Long userId, String code);
}
