package com.sqx.modules.pay.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author WALKMAN
 * @Description 支付宝订单参数
 **/
@Data
public class AliPayParamModel {

    /**
     * 系统交易订单号
     */
    @ApiModelProperty(value = "系统交易订单号")
    private String out_trade_no;

    /**
     * 订单金额
     */
    @ApiModelProperty(value = "订单金额")
    private String total_amount;

    /**
     * 标题
     */
    @ApiModelProperty(value = "标题")
    private String subject;

    /**
     * 商品标签-固定值
     */
    @ApiModelProperty(value = "商品标签-固定值")
    private String product_code;


}
