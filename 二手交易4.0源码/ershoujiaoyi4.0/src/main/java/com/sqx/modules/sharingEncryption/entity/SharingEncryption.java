package com.sqx.modules.sharingEncryption.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 分享加密表
 * @TableName sharing_encryption
 */
@Data
public class SharingEncryption implements Serializable {
    /**
     * 分享id
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty("分享id")
    private Long id;

    /**
     * 分享链接
     */
    @ApiModelProperty("分享链接")
    private String shareLink;

    /**
     * 邀请码
     */
    @ApiModelProperty("邀请码")
    private String invitationCode;

    /**
     * 商品id
     */
    @ApiModelProperty("商品id")
    private Long goodId;

    /**
     * 加密后的链接
     */
    @ApiModelProperty("加密后的链接")
    private String encryptLink;

    /**
     * 创建日期
     */
    @ApiModelProperty("创建日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date createTime;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    private static final long serialVersionUID = 1L;
}