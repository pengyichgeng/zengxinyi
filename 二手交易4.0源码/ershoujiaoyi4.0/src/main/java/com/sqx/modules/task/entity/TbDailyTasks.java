package com.sqx.modules.task.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 每日任务表
 * @TableName tb_daily_tasks
 */
@Data
public class TbDailyTasks implements Serializable {
    /**
     * 主键id
     */
    @TableId(value = "id",type = IdType.AUTO)
    @ApiModelProperty("id")
    private Long id;

    /**
     * 任务名称
     */
    @ApiModelProperty("任务名称")
    private String tasksName;

    /**
     * 任务奖励的金币数
     */
    @ApiModelProperty("任务奖励的金币数")
    private Integer species;

    /**
     * 任务类型
     */
    @ApiModelProperty("任务类型")
    private String taskType;

    /**
     * 是否一次性任务
     */
    @ApiModelProperty("是否一次性任务 0否 1是")
    private Integer oneMission;

    /**
     * 任务图片
     */
    @ApiModelProperty("任务图片")
    private String taskImg;

    /**
     * 根据前端传入的type来判断添加的任务类型是哪个
     * 1添加实名认证的任务 2添加邀请好友签到的任务 3添加商品发布的任务 4添加商品买卖的任务
     */
    @ApiModelProperty("根据前端传入的type来判断添加的任务类型是哪个 1添加实名认证的任务 2添加邀请好友签到的任务 3添加商品发布的任务 4添加商品买卖的任务")
    private Integer type;

    /**
     * 是否完成 true 已完成  false 未完成
     */
    @TableField(exist = false)
    @ApiModelProperty("是否完成 true 已完成  false 未完成")
    private boolean complete;

    private static final long serialVersionUID = 1L;
}