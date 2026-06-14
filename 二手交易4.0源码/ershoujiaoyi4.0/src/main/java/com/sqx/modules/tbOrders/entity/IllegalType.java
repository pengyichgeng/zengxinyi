package com.sqx.modules.tbOrders.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@ApiModel("illegal_type")
public class IllegalType implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("投诉类型id")
    private Long id;


    @ApiModelProperty("投诉类型")
    private String illegal;

    @ApiModelProperty("该投诉罚款金额")
    private BigDecimal forfeitMoney;

    public IllegalType() {}
}