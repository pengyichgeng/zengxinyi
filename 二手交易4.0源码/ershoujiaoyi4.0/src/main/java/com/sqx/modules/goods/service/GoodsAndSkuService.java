package com.sqx.modules.goods.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.modules.goods.entity.GoodsAndSku;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/10/16 16:29
 */
public interface GoodsAndSkuService extends IService<GoodsAndSku> {
    void deleteByGoodsId(Long goodId);
}
