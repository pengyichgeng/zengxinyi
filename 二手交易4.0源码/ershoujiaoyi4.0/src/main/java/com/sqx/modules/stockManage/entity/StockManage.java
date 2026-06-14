package com.sqx.modules.stockManage.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 
 * @TableName stock_manage
 */
@TableName(value ="stock_manage")
@Data
public class StockManage implements Serializable {
    /**
     * 库存id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 商品分类id
     */
    private Long labelId;

    /**
     * 商品分类名称
     */
    @TableField(exist = false)
    private String label;

    /**
     * 类型id
     */
    private Long typeId;

    /**
     * 类型名称
     */
    @TableField(exist = false)
    private String typeName;

    /**
     * 商品描述
     */
    private String goodTitle;

    /**
     * 回收的sku
     */
    @TableField(exist = false)
    private String goodSku;

    /**
     * 商品回收价
     */
    private BigDecimal putPrice;

    /**
     * 商品出售价
     */
    private BigDecimal outPrice;

    /**
     * 品牌id
     */
    private Long brandId;

    /**
     * 品牌名称
     */
    @TableField(exist = false)
    private String brandName;

    /**
     * 物品（型号）id
     */
    private Long recoveryId;

    /**
     * 物品（型号）名称
     */
    @TableField(exist = false)
    private String recoveryName;

    /**
     * 库存数量
     */
    private Integer stock;

    /**
     * 已出库存数量
     */
    private Integer outStock;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 出库时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date outTime;

    /**
     * 开始时间
     */
    @TableField(exist = false)
    private String startTime;

    /**
     * 结束时间
     */
    @TableField(exist = false)
    private String endTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}