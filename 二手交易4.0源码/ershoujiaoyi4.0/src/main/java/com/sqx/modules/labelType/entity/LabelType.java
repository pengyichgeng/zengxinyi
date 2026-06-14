package com.sqx.modules.labelType.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

import io.swagger.annotations.ApiModelProperty;

import java.time.LocalDateTime;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 分类标签
 *
 * @author wuChang
 * @since 2024-05-29
 */
@Data
@TableName("label_type")
public class LabelType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 标签id
     */
    @ApiModelProperty("标签id")
    @TableId(value = "label_id", type = IdType.AUTO)
    private Long labelId;

    /**
     * 标签名称
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("标签名称")
    private String label;

    /**
     * 是否已启用0否 1是
     */
    @ApiModelProperty("是否已启用0否 1是")
    private Integer isEnable;
    /**
     * 是否是回收类型 0否 1是
     */
    @ApiModelProperty("是否是回收类型 0否 1是")
    private Integer isRecovery;

    /**
     * 是否是商品分类 0否 1是
     */
    @ApiModelProperty("是否是商品分类 0否 1是")
    private Integer isType;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private Integer sort;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 标签图片
     */
    @ApiModelProperty("标签图片")
    private String labelImg;


}
