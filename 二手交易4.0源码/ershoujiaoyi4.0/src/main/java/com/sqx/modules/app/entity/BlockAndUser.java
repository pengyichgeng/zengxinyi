package com.sqx.modules.app.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @description：拉黑用户表
 * @author： qiao
 * @create： 2024/11/6 16:27
 */
@Data
public class BlockAndUser implements Serializable{

    private static final long serialVersionUID = 1L;

    /**
     * 拉黑id
     */
    @ApiModelProperty(value = "拉黑id")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 拉黑用户id
     */
    @ApiModelProperty(value = "拉黑用户id")
    private Long userId;

    /**
     * 被拉黑用户id
     */
    @ApiModelProperty(value = "被拉黑用户id")
    private Long blockUserId;

    /**
     * 拉黑时间
     */
    @ApiModelProperty(value = "拉黑时间")
    private LocalDateTime blockTime;


    /**
     * 拉黑用户头像
     */
    @ApiModelProperty(value = "拉黑用户头像")
    @TableField(exist = false)
    private String avatar;

    /**
     * 拉黑用户名
     */
    @ApiModelProperty(value = "拉黑用户名")
    @TableField(exist = false)
    private String userName;

    /**
     * 拉黑用户电话
     */
    @ApiModelProperty(value = "拉黑用户电话")
    @TableField(exist = false)
    private String phone;

    /**
     * 被拉黑用户头像
     */
    @ApiModelProperty(value = "被拉黑用户头像")
    @TableField(exist = false)
    private String blockAvatar;

    /**
     * 被拉黑用户名
     */
    @ApiModelProperty(value = "被拉黑用户名")
    @TableField(exist = false)
    private String blockUserName;

    /**
     * 被拉黑用户电话
     */
    @ApiModelProperty(value = "被拉黑用户电话")
    @TableField(exist = false)
    private String blockPhone;


}
