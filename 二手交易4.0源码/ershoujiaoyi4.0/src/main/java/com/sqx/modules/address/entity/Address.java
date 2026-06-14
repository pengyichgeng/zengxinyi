package com.sqx.modules.address.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @TableName address
 */
@Data
public class Address implements Serializable {
    /**
     * 主键id
     */
    @ApiModelProperty("主键id")
    @TableId(value = "address_id", type = IdType.AUTO)
    private Long addressId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 用户姓名
     */
    @ApiModelProperty("用户姓名")
    private String userName;

    /**
     * 用户电话
     */
    @ApiModelProperty("用户电话")
    private String userPhone;

    /**
     * 省
     */
    @ApiModelProperty("省")
    private String province;

    /**
     * 市
     */
    @ApiModelProperty("市")
    private String city;

    /**
     * 区
     */
    @ApiModelProperty("区")
    private String district;

    /**
     * 用户详细地址（用户手动输入的地址）
     */
    @ApiModelProperty("用户详细地址（用户手动输入的地址）")
    private String addressDetail;

    /**
     * 经度
     */
    @ApiModelProperty("经度")
    private Double lng;

    /**
     * 维度
     */
    @ApiModelProperty("维度")
    private Double lat;

    /**
     * 是否删除（0：未删除；1：删除）
     */
    @ApiModelProperty("是否删除（0：未删除；1：删除）")
    private Integer deleteFlag;

    /**
     * 默认地址 0：非默认   1：默认
     */
    @ApiModelProperty("默认地址 0：非默认   1：默认")
    private Integer addressDefault;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 修改时间
     */
    @ApiModelProperty("修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private static final long serialVersionUID = 1L;
}