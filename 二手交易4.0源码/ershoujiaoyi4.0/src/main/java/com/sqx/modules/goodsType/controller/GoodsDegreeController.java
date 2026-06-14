package com.sqx.modules.goodsType.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.goodsType.entity.GoodsDegree;
import com.sqx.modules.goodsType.service.GoodsDegreeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/10/14 14:20
 */
@RestController
@RequestMapping("/admin/goodsDegree/")
@Api(value = "商品新旧程度相关-管理端", tags = {"商品新旧程度相关-管理端"})
public class GoodsDegreeController {

    @Autowired
    private GoodsDegreeService goodsDegreeService;

    @PostMapping("addGoodsDegree")
    @ApiOperation("添加或修改商品新旧程度")
    public Result addGoodsDegree(@ApiParam("新旧程度实体") GoodsDegree goodsDegree) {
        return goodsDegreeService.addGoodsDegree(goodsDegree);
    }

    @PostMapping("delGoodsDegree")
    @ApiOperation("删除商品新旧程度")
    public Result delGoodsDegree(@ApiParam("新旧程度id")Long id) {
        return goodsDegreeService.delGoodsDegree(id);
    }

    @GetMapping("getGoodsDegreeById")
    @ApiOperation("获取商品新旧程度")
    public Result getGoodsDegreeById(@ApiParam("新旧程度id")Long id) {
        return goodsDegreeService.getGoodsDegreeById(id);
    }

    @GetMapping("getGoodsDegreeList")
    @ApiOperation("获取商品新旧程度列表")
    public Result getGoodsDegreeList(@ApiParam("页码")Integer page,
                                     @ApiParam("条数")Integer limit,
                                     @ApiParam("新旧程度实体")GoodsDegree goodsDegree) {
        return Result.success().put("data",goodsDegreeService.getGoodsDegreeList(page, limit, goodsDegree));
    }

}
