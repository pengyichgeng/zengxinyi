package com.sqx.modules.banner.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author fang
 * @date 2020/7/9
 */
@Data
@TableName("banner")
@AllArgsConstructor
@NoArgsConstructor
public class Banner implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * banner图id
     */
    @ApiModelProperty(value = "banner图id")
    @TableId(type = IdType.INPUT)
    private Long id;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private String createTime;

    /**
     * 名称
     */
    @ApiModelProperty(value = "名称")
    private String name;

    /**
     * 图片地址
     */
    @ApiModelProperty(value = "图片地址")
    private String imageUrl;

    /**
     * 状态 1正常 2隐藏
     */
    @ApiModelProperty(value = "状态 1正常 2隐藏")
    private Integer state;
    /**
     * 分类 1首页 2好店
     */
    @ApiModelProperty(value = "分类 1首页 2好店")
    private Integer type;

    /**
     * 分类1轮播图 2首页分类 2回收首页分类 5背景图 7好店首页轮播图
     */
    @ApiModelProperty(value = "分类1轮播图 2首页分类 2回收首页分类 5背景图 7好店首页轮播图")
    private Integer classify;

    /**
     * 跳转地址
     */
    @ApiModelProperty(value = "跳转地址")
    private String url;

    /**
     * 顺序
     */
    @ApiModelProperty(value = "顺序")
    private Integer sort;

    /**
     * 描述
     */
    @ApiModelProperty(value = "描述")
    private String describes;

}