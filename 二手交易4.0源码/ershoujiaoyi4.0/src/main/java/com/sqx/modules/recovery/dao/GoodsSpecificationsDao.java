package com.sqx.modules.recovery.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.recovery.entity.GoodsSpecifications;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author Admin
* @description 针对表【goods_specifications】的数据库操作Mapper
* @createDate 2024-06-28 10:50:20
* @Entity generator.domain.GoodsSpecifications
*/
@Mapper
public interface GoodsSpecificationsDao extends BaseMapper<GoodsSpecifications> {

//    List<GoodsSpecifications> selectChildrenByParentId(Long id);
}




