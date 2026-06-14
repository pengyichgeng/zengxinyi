package com.sqx.modules.goodsType.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 商品新旧程度表
 * @TableName goods_degree
 */
@Data
public class GoodsDegree implements Serializable {
    /**
     * 商品新旧id
     */
    @ApiModelProperty("商品新旧程度id")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 新旧程度的名称
     */
    @ApiModelProperty("新旧程度的名称")
    private String degreeName;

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