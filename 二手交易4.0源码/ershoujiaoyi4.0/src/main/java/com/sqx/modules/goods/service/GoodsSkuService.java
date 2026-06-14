package com.sqx.modules.goods.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.goods.entity.GoodsSku;

/**
* @author Admin
* @description 针对表【goods_sku(租赁物品的规格表)】的数据库操作Service
* @createDate 2024-10-09 14:49:21
*/
public interface GoodsSkuService extends IService<GoodsSku> {

    Result saveGoodsSku(GoodsSku goodsSku);

    Result deleteGoodsSku(Long id);

    Result selectGoodsSku(Long id);

    IPage<GoodsSku> selectGoodsSkuList(Integer page, Integer limit, GoodsSku goodsSku);


}
