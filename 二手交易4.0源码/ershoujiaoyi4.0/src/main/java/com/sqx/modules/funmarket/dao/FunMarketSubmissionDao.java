package com.sqx.modules.funmarket.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.funmarket.entity.FunMarketSubmission;
import com.sqx.modules.funmarket.vo.PriceCompareVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface FunMarketSubmissionDao extends BaseMapper<FunMarketSubmission> {

    IPage<FunMarketSubmission> selectSubmissionList(@Param("pages") Page<FunMarketSubmission> pages,
                                                    @Param("treasureId") Long treasureId,
                                                    @Param("userId") Long userId,
                                                    @Param("verifyStatus") Integer verifyStatus);

    List<FunMarketSubmission> selectApprovedByTreasureId(@Param("treasureId") Long treasureId);

    List<PriceCompareVo.SupermarketPrice> selectPriceCompareByBrand(@Param("brandName") String brandName);
}
