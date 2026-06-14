package com.sqx.modules.goodsType.dao;

import com.sqx.modules.goodsType.entity.GoodsType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 商品分类 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2024-05-30
 */
@Mapper
public interface GoodsTypeDao extends BaseMapper<GoodsType> {
//    List<GoodsType> listByTypeName(@Param("keywords")List<String> keywordList);
    List<GoodsType> listByTypeName(String typeName);
}
