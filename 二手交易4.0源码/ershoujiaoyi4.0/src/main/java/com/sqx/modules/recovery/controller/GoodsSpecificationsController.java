package com.sqx.modules.recovery.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.recovery.entity.GoodsSpecifications;
import com.sqx.modules.recovery.service.GoodsSpecificationsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/6/28 16:06
 */
@RestController
@RequestMapping("/admin/goodsSpecifications")
@Api(value = "商品规格相关-管理端",tags = {"商品规格相关-管理端"})
public class GoodsSpecificationsController {

    @Autowired
    private GoodsSpecificationsService goodsSpecificationsService;

    @PostMapping("/saveSpecifications")
    @ApiOperation("添加二手物品回收规格")
    public Result saveSpecifications(@ApiParam("商品规格实体")@RequestBody GoodsSpecifications goodsSpecifications) {
        return goodsSpecificationsService.saveGoodsSpecifications(goodsSpecifications);
    }

    @PostMapping("/updateSpecifications")
    @ApiOperation("修改二手物品回收规格")
    public Result updateSpecifications(@ApiParam("商品规格实体")@RequestBody GoodsSpecifications goodsSpecifications) {
        return goodsSpecificationsService.updateGoodsSpecifications(goodsSpecifications);
    }

    @PostMapping("/deleteSpecifications")
    @ApiOperation("删除二手物品回收规格")
    public Result deleteSpecifications(@ApiParam("商品规格id")@RequestParam(value = "id") Long id) {
        return goodsSpecificationsService.deleteGoodsSpecifications(id);
    }

    @GetMapping("/getSpecificationsList")
    @ApiOperation("获取二手物品回收规格列表")
    public Result getSpecificationsList(@ApiParam("页码")@RequestParam(value = "pageNum") Integer pageNum,
                                        @ApiParam("条数")@RequestParam(value = "pageSize") Integer pageSize,
                                        @ApiParam("二手物品回收估价id")@RequestParam(value = "recoveryId",required = false) Long recoveryId) throws IOException {
        return goodsSpecificationsService.getGoodsSpecificationsList(pageNum, pageSize, recoveryId);
    }

    @GetMapping("/getSpecificationsById")
    @ApiOperation("获取二手物品回收规格详情")
    public Result getSpecificationsById(@ApiParam("商品规格id")@RequestParam(value = "id") Long id) {
        return goodsSpecificationsService.getGoodsSpecificationsById(id);
    }

    @GetMapping("getFirstSpecificationsList")
    @ApiOperation("获取一级规格列表")
    public Result getFirstSpecificationsList(@ApiParam("页码")Integer pageNum,
                                             @ApiParam("条数")Integer pageSize,
                                             @ApiParam("商品规格实体")GoodsSpecifications goodsSpecifications){
        return goodsSpecificationsService.getFirstSpecificationsList(pageNum, pageSize, goodsSpecifications);
    }

    @GetMapping("getSecondSpecificationsList")
    @ApiOperation("获取二级规格列表")
    public Result getSecondSpecificationsList(@ApiParam("页码")Integer pageNum,
                                              @ApiParam("条数")Integer pageSize,
                                              @ApiParam("商品规格父id，暂未使用")Long parentId){
        return goodsSpecificationsService.getSecondSpecificationsList(pageNum, pageSize, parentId);
    }
}
