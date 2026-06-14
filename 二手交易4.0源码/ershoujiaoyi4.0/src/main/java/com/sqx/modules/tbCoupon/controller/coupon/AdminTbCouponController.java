package com.sqx.modules.tbCoupon.controller.coupon;

import com.sqx.common.utils.Result;
import com.sqx.modules.sys.controller.AbstractController;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Api(value = "管理端-优惠券", tags = {"管理端-优惠券"})
@RequestMapping(value = "/admin/coupon/")
public class AdminTbCouponController extends AbstractController {

    @Autowired
    private TbCouponService tbCouponService;

    @ApiOperation("发布优惠券")
    @PostMapping(value = "addCoupon")
    public Result addCoupon(@ApiParam("优惠券实体")TbCoupon tbCoupon) {

        return tbCouponService.addCoupon(tbCoupon);
    }

    @ApiOperation("获取优惠券列表")
    @GetMapping(value = "getCouponPageList")
    public Result getCouponPageList(@ApiParam("页码")Integer page,
                                    @ApiParam("条数")Integer limit,
                                    @ApiParam("优惠券实体")TbCoupon tbCoupon) {
        return Result.success().put("data", tbCouponService.getCouponPageList(page, limit, tbCoupon));
    }

    @ApiOperation("删除发布的优惠券")
    @PostMapping(value = "deleteCoupon")
    public Result deleteCoupon(@ApiParam("优惠券id")Long couponId) {
        return tbCouponService.deleteCoupon(couponId);
    }

    @ApiOperation("修改优惠券信息")
    @PostMapping(value = "updateCoupon")
    public Result updateCoupon(@ApiParam("优惠券实体")TbCoupon tbCoupon) {

        return tbCouponService.updateCoupon(tbCoupon);
    }
}