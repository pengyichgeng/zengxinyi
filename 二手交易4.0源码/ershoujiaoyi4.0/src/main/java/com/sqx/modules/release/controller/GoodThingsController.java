package com.sqx.modules.release.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.release.entity.TbGoodThings;
import com.sqx.modules.release.service.TbGoodThingsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/9 10:07
 */
@RestController
@RequestMapping("/app/goodThings")
@Api(value = "分享好物-用户端", tags = {"分享好物-用户端"})
public class GoodThingsController {

    @Autowired
    private TbGoodThingsService tbGoodThingsService;

    @Login
    @PostMapping(value = "/savaGoodThings")
    @ApiOperation("添加分享好物")
    public Result savaGoodThings(@ApiParam("分享好物实体")TbGoodThings tbGoodThings,@ApiParam("用户id") @RequestAttribute("userId") Long userId) {
        tbGoodThings.setUserId(userId);
        return tbGoodThingsService.savaGoodThings(tbGoodThings);
    }

    @Login
    @PostMapping(value = "/updateGoodThings")
    @ApiOperation("修改分享好物")
    public Result updateGoodThings(@ApiParam("分享好物实体")TbGoodThings tbGoodThings, @ApiParam("用户id")@RequestAttribute("userId") Long userId) {
        tbGoodThings.setUserId(userId);
        return tbGoodThingsService.updateGoodThings(tbGoodThings);
    }

    @Login
    @DeleteMapping(value = "/deleteGoodThings")
    @ApiOperation("删除分享好物")
    public Result deleteGoodThings(@ApiParam("用户id")@RequestAttribute("userId") Long userId,
                                   @ApiParam("分享好物id")@RequestParam("id") Long id) {
        return tbGoodThingsService.deleteGoodThings(userId, id);
    }

    @GetMapping(value = "/getGoodThingsById")
    @ApiOperation("查看分享好物详情")
    public Result getGoodThingsById(@ApiParam("分享好物id")@RequestParam("id") Long id) {
        return tbGoodThingsService.getGoodThingsById(id);
    }

    @GetMapping(value = "/getGoodThingsList")
    @ApiOperation("查看分享好物列表")
    public Result getGoodThingsList(@ApiParam("页码")@RequestParam(value = "pageNum") Integer pageNum,
                                    @ApiParam("条数")@RequestParam(value = "pageSize") Integer pageSize) {
        return tbGoodThingsService.getGoodThingsList(pageNum, pageSize);
    }
}
