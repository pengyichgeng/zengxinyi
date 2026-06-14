package com.sqx.modules.funmarket.controller.app;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.funmarket.entity.FunMarketSubmission;
import com.sqx.modules.funmarket.service.IFunMarketPointsService;
import com.sqx.modules.funmarket.service.IFunMarketSubmissionService;
import com.sqx.modules.funmarket.service.IFunMarketTreasureService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app/funMarket/")
@Api(value = "趣超市-APP端", tags = {"趣超市-APP端"})
public class AppFunMarketController {

    @Autowired
    private IFunMarketTreasureService treasureService;

    @Autowired
    private IFunMarketSubmissionService submissionService;

    @Autowired
    private IFunMarketPointsService pointsService;

    @GetMapping("getTreasureList")
    @ApiOperation("宝藏列表（当前进行中）")
    public Result getTreasureList(@ApiParam(value = "页码") Integer page,
                                  @ApiParam(value = "条数") Integer limit) {
        if (limit != null && limit > 50) limit = 50;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return treasureService.getActiveTreasureList(page, limit);
    }

    @GetMapping("getTreasureDetail")
    @ApiOperation("宝藏详情（含已参与人数、剩余名额）")
    public Result getTreasureDetail(@ApiParam(value = "宝藏id") Long treasureId) {
        return treasureService.getTreasureById(treasureId);
    }

    @Login
    @PostMapping("submitTreasure")
    @ApiOperation("提交宝藏")
    public Result submitTreasure(@ApiParam(value = "用户id") @RequestAttribute("userId") Long userId,
                                  @RequestBody FunMarketSubmission submission) {
        return submissionService.submitTreasure(userId, submission);
    }

    @Login
    @GetMapping("getMySubmissions")
    @ApiOperation("我的提交记录")
    public Result getMySubmissions(@ApiParam(value = "用户id") @RequestAttribute("userId") Long userId,
                                    @ApiParam(value = "页码") Integer page,
                                    @ApiParam(value = "条数") Integer limit) {
        if (limit != null && limit > 50) limit = 50;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return submissionService.getMySubmissions(page, limit, userId);
    }

    @GetMapping("getPriceCompare")
    @ApiOperation("比价页面数据（按品类聚合各超市商品价格）")
    public Result getPriceCompare(@ApiParam(value = "品牌名称") String brandName,
                                   @ApiParam(value = "页码") Integer page,
                                   @ApiParam(value = "条数") Integer limit) {
        if (limit != null && limit > 50) limit = 50;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return submissionService.getPriceCompare(brandName, page, limit);
    }

    @Login
    @GetMapping("getPointsRank")
    @ApiOperation("积分排行榜")
    public Result getPointsRank(@ApiParam(value = "类型 week/month/all") String type,
                                 @ApiParam(value = "页码") Integer page,
                                 @ApiParam(value = "条数") Integer limit,
                                 @RequestAttribute(value = "userId", required = false) Long currentUserId) {
        if (limit != null && limit > 50) limit = 50;
        if (page == null || page < 1) page = 1;
        if (limit == null || limit < 1) limit = 10;
        return pointsService.getRankList(page, limit, type, currentUserId);
    }

    @Login
    @GetMapping("getMyPoints")
    @ApiOperation("我的积分")
    public Result getMyPoints(@ApiParam(value = "用户id") @RequestAttribute("userId") Long userId) {
        return pointsService.getMyPoints(userId);
    }
}
