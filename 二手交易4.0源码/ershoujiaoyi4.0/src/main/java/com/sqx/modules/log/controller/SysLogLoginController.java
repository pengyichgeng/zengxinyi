package com.sqx.modules.log.controller;

import com.alibaba.fastjson.JSONObject;
import com.sqx.common.utils.Result;
import com.sqx.modules.log.service.SysLogLoginService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * 登录日志
 *
 * @author fang
 *
 */
@RestController
@RequestMapping("sys/log/login")
@Api(tags = "登录日志")
public class SysLogLoginController {

    @Autowired
    private SysLogLoginService sysLogLoginService;

    @PostMapping("/page")
    @ApiOperation("分页")
    public Result page(@ApiParam("参数")@RequestBody JSONObject params) {
        Result page = sysLogLoginService.page(params);
        return page;
    }


}