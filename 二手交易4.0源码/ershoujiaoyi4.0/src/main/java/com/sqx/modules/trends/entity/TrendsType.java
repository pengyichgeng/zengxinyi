package com.sqx.modules.trends.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 动态类型
 * @TableName trends_type
 */
@Data
public class TrendsType implements Serializable {
    /**
     * 动态类型id
     */
    @ApiModelProperty("动态类型id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 动态类型的名称
     */
    @ApiModelProperty("动态类型的名称")
    private String typeName;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private Integer sort;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty("创建时间")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}