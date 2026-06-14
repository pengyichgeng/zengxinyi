package com.sqx.modules.goods.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.goods.entity.GoodsSku;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Admin
* @description 针对表【goods_sku(租赁物品的规格表)】的数据库操作Mapper
* @createDate 2024-10-09 14:49:21
* @Entity generator.domain.GoodsSku
*/
@Mapper
public interface GoodsSkuDao extends BaseMapper<GoodsSku> {

}




