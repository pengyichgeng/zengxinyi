package com.sqx.modules.brand.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 二手物品品牌分类表
 * @TableName brand
 */
@Data
public class Brand implements Serializable {
    /**
     * 
     */
    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty(value = "二手物品品牌分类表id")
    private Long id;

    /**
     * 分类id
     */
    @ApiModelProperty("标签分类id")
    private Long labelId;

    /**
     * 品牌类型名称
     */
    @ApiModelProperty("品牌名称")
    private String brandName;

    /**
     * 品牌类型图片
     */
    @ApiModelProperty("品牌图片")
    private String img;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private String sort;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date createTime;

    /**
     * 状态 1正常 2隐藏
     */
    @ApiModelProperty("状态 1正常 2隐藏")
    private Integer state;

    /**
     * 分类 1banner图 2金刚区分类
     */
    @ApiModelProperty("分类 1banner图 2金刚区分类")
    private Integer classify;

    /**
     * 标签类型名称
     */
    @ApiModelProperty("标签类型名称")
    @TableField(exist = false)
    private String labelName;

    /**
     * 是否热门品牌：1是热门品牌
     */
    @ApiModelProperty("是否热门品牌：1是热门品牌")
    private Integer isHot;

    /**
     * 是否是回收类型 0否 1是
     */
    @ApiModelProperty("是否是回收类型 0否 1是")
    @TableField(exist = false)
    private Integer isRecovery;

    private static final long serialVersionUID = 1L;
}