package com.sqx.modules.funmarket.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.entity.FunMarketTreasure;

public interface IFunMarketTreasureService extends IService<FunMarketTreasure> {

    Result getTreasureList(Integer page, Integer limit, Integer status);

    Result getTreasureById(Long treasureId);

    Result saveTreasure(FunMarketTreasure treasure);

    Result updateTreasure(FunMarketTreasure treasure);

    Result deleteTreasure(Long treasureId);

    Result getActiveTreasureList(Integer page, Integer limit);
}
