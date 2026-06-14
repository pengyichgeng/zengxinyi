package com.sqx.modules.goods.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 物品的规格表
 * @TableName goods_sku
 */
@Data
public class GoodsSku implements Serializable {
    /**
     * 商品规格表id
     */
    @ApiModelProperty("商品规格表id")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 商品id
     */
    @ApiModelProperty("商品id")
    private Long goodId;

    /**
     * 新旧程度（如7成新 99新等）
     */
    @ApiModelProperty("新旧程度（如7成新 99新等），暂未使用")
    private String degree;

    /**
     * 颜色
     */
    @ApiModelProperty("颜色，暂未使用")
    private String color;

    /**
     * 尺寸（或手机容量大小）
     */
    @ApiModelProperty("尺寸（或手机容量大小），暂未使用")
    private String size;

    /**
     * 重量
     */
    @ApiModelProperty("重量，暂未使用")
    private BigDecimal weight;

    /**
     * 网络类型（全网通等）
     */
    @ApiModelProperty("网络类型（全网通等），暂未使用")
    private String networkType;

    /**
     * 版本类型（中国大陆等）
     */
    @ApiModelProperty("版本类型（中国大陆等），暂未使用")
    private String versionType;

    /**
     * 库存数量
     */
    @ApiModelProperty("库存数量，暂未使用")
    private Integer stockQuantity;

    /**
     * 是否删除：0未删除 1已删除
     */
    @ApiModelProperty("是否删除：0未删除 1已删除")
    private Integer deleteFlag;

    /**
     * 创建人
     */
    @ApiModelProperty("创建人，暂未使用")
    private Integer createBy;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private Date createTime;

    /**
     * 修改人
     */
    @ApiModelProperty("修改人，暂未使用")
    private Integer updateBy;

    /**
     * 修改时间
     */
    @ApiModelProperty("修改时间")
    private Date updateTime;

    /**
     * 属性名称
     */
    @ApiModelProperty("属性名称")
    private String attrName;

    /**
     * 属性值
     */
    @ApiModelProperty("属性值")
    private String attrValue;

    private static final long serialVersionUID = 1L;
}