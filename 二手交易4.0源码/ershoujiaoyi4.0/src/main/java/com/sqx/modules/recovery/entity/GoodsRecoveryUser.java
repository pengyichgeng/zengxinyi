package com.sqx.modules.recovery.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 用户和二手物品回收估价关联表
 * @TableName goods_recovery_user
 */
@Data
public class GoodsRecoveryUser implements Serializable {
    /**
     * 
     */
    @ApiModelProperty("主键id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 二手物品回收估价表id
     */
    @ApiModelProperty("二手物品回收估价表id")
    private Long recoveryId;

    /**
     * 物品总价
     */
    @ApiModelProperty("物品总价")
    private BigDecimal totalPrice;

    private static final long serialVersionUID = 1L;
}