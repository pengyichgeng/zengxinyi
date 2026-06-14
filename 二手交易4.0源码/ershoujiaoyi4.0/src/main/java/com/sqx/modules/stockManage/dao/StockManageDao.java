package com.sqx.modules.stockManage.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.stockManage.entity.StockManage;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author Admin
* @description 针对表【stock_manage】的数据库操作Mapper
* @createDate 2025-03-06 16:26:09
* @Entity com.sqx.modules.stockManage.entity.StockManage
*/
@Mapper
public interface StockManageDao extends BaseMapper<StockManage> {

    IPage<StockManage> selectPageByAllId(@Param("pages") IPage<StockManage> pages,
                                         @Param("stockManage") StockManage stockManage);

    List<StockManage> selectListByStockManage(@Param("date") String date,
                                              @Param("type") Integer type);
}




