package com.sqx.modules.task.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 用户每日任务完成情况表
 * @TableName tb_user_task
 */
@Data
public class TbUserTask implements Serializable {
    /**
     * 用户每日任务id
     */
    @TableId(value = "id",type = IdType.AUTO)
    @ApiModelProperty("用户每日任务id")
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 任务id
     */
    @ApiModelProperty("任务id")
    private Long taskId;

    /**
     * 是否完成： 0未完成  1已完成
     */
    @ApiModelProperty("是否完成： 0未完成  1已完成")
    private Integer state;

    /**
     * 是否领取奖励： 0未领取  1已领取
     */
    @ApiModelProperty("是否领取奖励： 0未领取  1已领取")
    private Integer rewardClaimed;

    /**
     * 完成时间
     */
    @ApiModelProperty("完成时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}