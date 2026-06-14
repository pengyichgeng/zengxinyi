package com.sqx.modules.tbOrders.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.tbOrders.entity.IllegalType;

public interface IllegalTypeService extends IService<IllegalType> {

    Result selectIllegalTypeList();

    Result selectIllegalTypePage(Integer page, Integer limit,IllegalType illegalType);

    Result insertIllegalType(IllegalType illegalType);

    Result updateIllegalType(IllegalType illegalType);

    Result deleteIllegalType(Long id);
}
