package com.sqx.modules.app.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.app.entity.TbFootprint;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Admin
* @description 针对表【tb_footprint】的数据库操作Mapper
* @createDate 2024-07-05 15:36:56
* @Entity generator.domain.TbFootprint
*/
@Mapper
public interface TbFootprintDao extends BaseMapper<TbFootprint> {

    List<TbFootprint> selectByUserId(@Param("userId") Long userId,
                                     @Param("status")Integer status);

    int selectCountByGoodId(Long userId);
}




