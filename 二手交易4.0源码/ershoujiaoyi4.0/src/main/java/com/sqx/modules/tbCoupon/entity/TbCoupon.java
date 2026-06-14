package com.sqx.modules.tbCoupon.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author www.javacoder.top
 * @since 2022-11-18
 */
@Data
public class TbCoupon implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "coupon_id", type = IdType.AUTO)
    @ApiModelProperty("优惠券id")
    private Long couponId;

    /**
     * 优惠券名称
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("优惠券名称")
    private String couponName;

    /**
     * 优惠券图片
     */
    @ApiModelProperty("优惠券图片")
    private String couponPicture;

    /**
     * 有效期天数
     */
    @ApiModelProperty("有效期天数")
    private Integer validDays;

    /**
     * 优惠券可使用订单最低金额
     */
    @ApiModelProperty("优惠券可使用订单最低金额")
    private BigDecimal minMoney;

    /**
     * 优惠券抵扣金额
     */
    @ApiModelProperty("优惠券抵扣金额")
    private BigDecimal money;
    /**
     * 是否删除 0未删除 1已删除
     */
    @TableLogic
    @ApiModelProperty("是否删除 0未删除 1已删除")
    private Integer deleteFlag;
    /**
     * 是否启用 0未启用 1已启用
     */
    @ApiModelProperty("是否启用 0未启用 1已启用")
    private Integer isEnable;
    /**
     * 最多领取或购买数量(0为不限制数量)
     */
    @ApiModelProperty("最多领取或购买数量(0为不限制数量)")
    private Integer maxReceive;
    /**
     * 优惠券数量
     */
    @ApiModelProperty("优惠券数量")
    private Integer couponNum;
    /**
     * 商家昵称
     */
    @TableField(exist = false)
    @ApiModelProperty("商家昵称")
    private String shopName;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
