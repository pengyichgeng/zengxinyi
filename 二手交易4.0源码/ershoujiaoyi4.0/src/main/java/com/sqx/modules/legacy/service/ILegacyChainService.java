package com.sqx.modules.legacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.legacy.entity.LegacyChain;
import com.sqx.modules.legacy.vo.LegacyChainVo;

import java.util.List;

public interface ILegacyChainService extends IService<LegacyChain> {

    /**
     * 获取传承链（按sequence排序，最近5任+更早折叠，处理匿名）
     */
    List<LegacyChainVo> getChainByCode(String code);

    /**
     * 转让时添加旧主人的传承链记录
     */
    Result addChainRecord(Long goodId, String code, Long ownerUserId, String ownerNickname, Integer isAnonymous, String story, String message);

    /**
     * 获取商品传承链
     */
    List<LegacyChainVo> getChainByGoodId(Long goodId);
}
