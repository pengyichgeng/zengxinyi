package com.sqx.modules.release.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 发布闲置物品表
 * @TableName tb_release_unused
 */
@Data
public class TbReleaseUnused implements Serializable {
    /**
     * 主键id
     */
    @ApiModelProperty("闲置物品id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 闲置物品描述
     */
    @ApiModelProperty("闲置物品描述")
    private String description;

    /**
     * 物品图片
     */
    @ApiModelProperty("物品图片")
    private String img;

    /**
     * 0上架  1下架
     */
    private Integer isGround;

    /**
     * 发布的位置
     */
    @ApiModelProperty("发布物品的位置")
    private String location;

    /**
     * 发布物品的价格
     */
    @ApiModelProperty("发布物品的价格")
    private BigDecimal price;

    /**
     * 发货方式：0邮寄 1包邮 2自取
     */
    @ApiModelProperty("发货方式：0邮寄 1包邮 2自取")
    private Integer delivery;

    /**
     * 任务id
     */
    @ApiModelProperty("任务id")
    @TableField(exist = false)
    private Long taskId;

    /**
     * 新旧程度
     */
    @ApiModelProperty("新旧程度")
    private String degree;

    /**
     * 品牌名称
     */
    @ApiModelProperty("品牌名称")
    private String brandName;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}