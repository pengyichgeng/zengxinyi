package com.sqx.modules.tbOrders.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.tbOrders.service.IllegalTypeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/illegalType")
@Api(value = "用户端-投诉类型", tags = {"用户端-投诉类型"})
public class AppIllegalTypeController {

    @Autowired
    private IllegalTypeService illegalTypeService;

    @ApiOperation("查（不分页）")
    @GetMapping(value = "selectIllegalTypeList")
    public Result selectIllegalTypeList(){
        return illegalTypeService.selectIllegalTypeList();
    }

}
