package com.sqx.modules.message.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.sqx.modules.app.entity.UserEntity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @author fang
 * @date 2020/7/13
 */
@Data
@TableName("message_info")
public class MessageInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    /**
     * 消息id
     */
    @ApiModelProperty("消息id")
    private Long id;

    /**
     * 内容
     */
    @ApiModelProperty("消息内容")
    private String content;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    private String createAt;

    /**
     * 图片
     */
    @ApiModelProperty("图片")
    private String image;

    /**
     * is_see
     */
    @ApiModelProperty("是否已读")
    private String isSee;

    /**
     * send_state
     */
    @ApiModelProperty("发送状态")
    private String sendState;

    /**
     * send_time
     */
    @ApiModelProperty("发送时间")
    private String sendTime;

    /**
     * 分类
     */
    @ApiModelProperty("消息分类")
    private String state;

    /**
     * 标题
     */
    @ApiModelProperty("消息标题")
    private String title;

    /**
     * 地址
     */
    @ApiModelProperty("地址")
    private String url;

    /**
     * type
     */
    @ApiModelProperty("消息类型")
    private String type;
    /**
     * 联系方式
     */
    @ApiModelProperty("联系方式")
    private String phone;

    /**
     * platform  来源
     * 1 聊天页面新增投诉功按钮
     * 2 用户主页新增投诉按钮
     * 3 动态详情新增投诉按钮

     */
    @ApiModelProperty("来源 1 聊天页面新增投诉功按钮 2 用户主页新增投诉按钮 3 动态详情新增投诉按钮")
    private Integer platform;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private String userId;

    /**
     * 用户名
     */
    @ApiModelProperty("用户名")
    private String userName;

    /**
     * 头像
     */
    @ApiModelProperty("头像")
    @TableField(exist = false)
    private String avatar;

    /**
     * 审核内容
     */
    @ApiModelProperty("审核内容")
    private String auditContent;

    /**
     * 审核状态 1不做处理 2封号 3下架内容
     */
    @ApiModelProperty("审核状态 1不做处理 2封号 3下架内容")
    private Integer status;

    /**
     * 被举报用户
     */
    @ApiModelProperty("被举报用户")
    private String byUserId;

    @TableField(exist = false)
    @ApiModelProperty("被举报用户名")
    private String byUserName;

    /**
     * 来源id
     */
    @ApiModelProperty("来源id")
    private Long platformId;
    /**
     * 服务id
     */
    @ApiModelProperty("服务id")
    private Long dataId;
    /**
     * 店铺id
     */
    @ApiModelProperty("店铺id")
    private Long shopId;


    @TableField(exist = false)
    @ApiModelProperty("用户信息")
    private UserEntity userEntity;

    public MessageInfo() {}

}