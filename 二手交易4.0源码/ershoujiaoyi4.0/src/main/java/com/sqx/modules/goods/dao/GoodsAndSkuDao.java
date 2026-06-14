package com.sqx.modules.goods.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.goods.entity.GoodsAndSku;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Admin
* @description 针对表【goods_and_sku(商品和规格中间表)】的数据库操作Mapper
* @createDate 2024-10-14 10:18:45
* @Entity generator.domain.GoodsAndSku
*/
@Mapper
public interface GoodsAndSkuDao extends BaseMapper<GoodsAndSku> {

    void deleteBySkuId(Long goodId);
}




