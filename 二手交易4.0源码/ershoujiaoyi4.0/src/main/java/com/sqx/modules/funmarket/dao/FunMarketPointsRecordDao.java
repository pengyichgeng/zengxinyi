package com.sqx.modules.funmarket.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.funmarket.entity.FunMarketPointsRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface FunMarketPointsRecordDao extends BaseMapper<FunMarketPointsRecord> {

    IPage<FunMarketPointsRecord> selectPointsRecordPage(@Param("pages") Page<FunMarketPointsRecord> pages,
                                                         @Param("userId") Long userId);
}
