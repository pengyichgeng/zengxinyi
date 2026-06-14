package com.sqx.modules.stockManage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.Result;
import com.sqx.modules.stockManage.entity.StockManage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author Admin
 * @description 针对表【stock_manage】的数据库操作Service
 * @createDate 2025-03-06 16:26:09
 */
public interface StockManageService extends IService<StockManage> {

    Result addStockManage(StockManage stockManage);

    Result deleteStockManage(Long id);

    Result selectStockManageById(Long id);

    IPage<StockManage> getStockManageList(Integer page, Integer limit, StockManage stockManage);


}
