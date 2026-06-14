package com.sqx.modules.goodsMessage.entity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.annotation.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import io.swagger.annotations.ApiModelProperty;
import java.time.LocalDateTime;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 商品留言
 *
 * @author wuChang
 * @since 2024-06-03
 */
@Data
@TableName("goods_message")
public class GoodsMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 留言id
     */
    @ApiModelProperty("留言id")
    @TableId(value = "message_id", type = IdType.AUTO)
    private Long messageId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 商品id
     */
    @ApiModelProperty("商品id")
    private Long goodId;

    /**
     * 留言内容
     */
    @ApiModelProperty("留言内容")
    private String messageContent;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 是否已删除 0否 1是
     */
    @ApiModelProperty("是否已删除 0否 1是")
    private Integer isDelete;

    /**
     * 删除人 1:卖家 2:买家 3:管理员
     */
    @ApiModelProperty("删除人 1卖家 2买家 3管理员")
    private Integer deleteUser;

    /**
     * 留言用户昵称
     */
    @ApiModelProperty("留言用户昵称")
    @TableField(exist = false)
    private String userName;
    /**
     * 留言用户头像
     */
    @ApiModelProperty("留言用户昵称")
    @TableField(exist = false)
    private String avatar;

    /**
     * 留言的数量
     */
    @ApiModelProperty("留言的数量")
    @TableField(exist = false)
    private Integer messageCount;


    /**
     * 回复评论的id
     */
    @ApiModelProperty("回复评论的id")
    private Long parentMessageId;

    /**
     * 被回复的用户id
     */
    @ApiModelProperty("被回复的用户id")
    private Long byUserId;

    /**
     * 被回复的用户昵称
     */
    @ApiModelProperty("被回复的用户昵称")
    @TableField(exist = false)
    private String byUserName;

    /**
     * 被回复的用户头像
     */
    @ApiModelProperty("被回复的用户头像")
    @TableField(exist = false)
    private String byAvatar;

    /**
     * 被回复的列表
     */
    @ApiModelProperty("被回复的列表")
    @TableField(exist = false)
    private List<GoodsMessage> goodsMessageList;
}
