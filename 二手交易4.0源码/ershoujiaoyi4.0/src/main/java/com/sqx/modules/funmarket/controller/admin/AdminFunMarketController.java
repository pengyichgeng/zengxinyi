package com.sqx.modules.funmarket.controller.admin;

import com.sqx.common.utils.Result;
import com.sqx.modules.funmarket.entity.FunMarketTreasure;
import com.sqx.modules.funmarket.service.IFunMarketSubmissionService;
import com.sqx.modules.funmarket.service.IFunMarketTreasureService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/funMarket/")
@Api(value = "趣超市-管理端", tags = {"趣超市-管理端"})
@RequiresRoles("admin")
public class AdminFunMarketController {

    @Autowired
    private IFunMarketTreasureService treasureService;

    @Autowired
    private IFunMarketSubmissionService submissionService;

    @GetMapping("getTreasureList")
    @ApiOperation("宝藏管理列表")
    public Result getTreasureList(@ApiParam(value = "页码") Integer page,
                                   @ApiParam(value = "条数") @ApiParam(value = "最大100条") Integer limit,
                                   @ApiParam(value = "状态 1进行中 2已结束") Integer status) {
        if (limit != null && limit > 100) limit = 100;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return treasureService.getTreasureList(page, limit, status);
    }

    @PostMapping("saveTreasure")
    @ApiOperation("新增/编辑宝藏")
    public Result saveTreasure(@RequestBody FunMarketTreasure treasure) {
        if (treasure.getTreasureId() != null) {
            return treasureService.updateTreasure(treasure);
        }
        return treasureService.saveTreasure(treasure);
    }

    @PostMapping("deleteTreasure")
    @ApiOperation("删除宝藏")
    public Result deleteTreasure(@ApiParam(value = "宝藏id") Long treasureId) {
        return treasureService.deleteTreasure(treasureId);
    }

    @GetMapping("getSubmissionList")
    @ApiOperation("提交记录列表（支持状态筛选）")
    public Result getSubmissionList(@ApiParam(value = "页码") Integer page,
                                     @ApiParam(value = "条数") Integer limit,
                                     @ApiParam(value = "宝藏id") Long treasureId,
                                     @ApiParam(value = "用户id") Long userId,
                                     @ApiParam(value = "审核状态 0待审核 1通过 2未通过 3存疑") Integer verifyStatus) {
        if (limit != null && limit > 100) limit = 100;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return submissionService.getSubmissionList(page, limit, treasureId, userId, verifyStatus);
    }

    @GetMapping("getPendingQueue")
    @ApiOperation("待审核队列")
    public Result getPendingQueue(@ApiParam(value = "页码") Integer page,
                                   @ApiParam(value = "条数") Integer limit) {
        if (limit != null && limit > 100) limit = 100;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return submissionService.getPendingQueue(page, limit);
    }

    @PostMapping("adminVerify")
    @ApiOperation("人工审核")
    public Result adminVerify(@ApiParam(value = "提交id") Long submissionId,
                               @ApiParam(value = "审核状态 1通过 2未通过 3存疑") Integer verifyStatus,
                               @ApiParam(value = "管理员备注") String adminRemark) {
        return submissionService.adminVerify(submissionId, verifyStatus, adminRemark);
    }

    @PostMapping("updatePrizeConfig")
    @ApiOperation("积分配置更新")
    public Result updatePrizeConfig(@RequestBody FunMarketTreasure treasure) {
        return treasureService.updateTreasure(treasure);
    }
}
