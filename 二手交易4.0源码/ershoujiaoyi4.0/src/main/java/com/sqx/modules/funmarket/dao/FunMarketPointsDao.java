package com.sqx.modules.funmarket.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.funmarket.entity.FunMarketPoints;
import com.sqx.modules.funmarket.vo.PointsRankVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FunMarketPointsDao extends BaseMapper<FunMarketPoints> {

    IPage<PointsRankVo> selectRankList(@Param("pages") Page<PointsRankVo> pages, @Param("type") String type);
}
