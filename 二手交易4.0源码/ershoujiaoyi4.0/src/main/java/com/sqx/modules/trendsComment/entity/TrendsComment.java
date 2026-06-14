package com.sqx.modules.trendsComment.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 动态评论
 *
 * @author wuChang
 * @since 2023-09-26
 */
@Data
@TableName("trends_comment")
public class TrendsComment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 评论id
     */
    @ApiModelProperty("评论id")
    @TableId(value = "comment_id", type = IdType.AUTO)
    private Long commentId;

    /**
     * 动态id
     */
    @ApiModelProperty("动态id")
    private Long trendsId;

    /**
     * 评论内容
     */
    @ApiModelProperty("评论内容")
    private String commentContent;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 评论用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;
    /**
     * 回复的评论id
     */
    @ApiModelProperty("回复的评论id")
    private Long parentCommentId;
    /**
     * 被评论人id
     */
    @ApiModelProperty("被评论人id")
    private Long byUserId;
    /**
     * 被回复人是否已查看0否 1是
     */
    @ApiModelProperty("被回复人是否已查看0否 1是")
    private Integer isLook;

    /**
     * 是否删除  1删除
     */
    @ApiModelProperty("是否删除  1删除")
    private Integer isDelete;

    /**
     * 评论人昵称
     */
    @ApiModelProperty("评论人昵称")
    @TableField(exist = false)
    private String userName;
    /**
     * 评论人头像
     */
    @ApiModelProperty("评论人头像")
    @TableField(exist = false)
    private String avatar;

    /**
     * 被评论人昵称
     */
    @ApiModelProperty("评论人昵称")
    @TableField(exist = false)
    private String byUserName;
    /**
     * 被评论人头像
     */
    @ApiModelProperty("评论人头像")
    @TableField(exist = false)
    private String byAvatar;


    /**
     * 点赞数
     */
    @ApiModelProperty("点赞数")
    @TableField(exist = false)
    private int likeCount;

}
