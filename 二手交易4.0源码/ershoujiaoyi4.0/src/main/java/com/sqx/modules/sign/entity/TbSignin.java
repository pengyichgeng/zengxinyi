package com.sqx.modules.sign.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

/**
 * 用户签到表
 * @TableName tb_signin
 */
@Data
public class TbSignin implements Serializable {
    /**
     * 主键id
     */
    @ApiModelProperty("主键id")
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 签到日期
     */
    @ApiModelProperty("签到日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate checkInDate;

    // 添加方法来方便设置日期字符串
    public void setCheckInDate(String checkInDateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.checkInDate = LocalDate.parse(checkInDateString, formatter);
    }

    /**
     * 用户连续签到的天数
     */
    @ApiModelProperty("用户连续签到的天数")
    private Integer consecutiveDays;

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

    /**
     * 0未签  1已签  -1断签
     */
    @ApiModelProperty("0未签  1已签  -1断签")
    private Integer signStatus;

    /**
     * 任务表id
     */
    @ApiModelProperty("任务表id")
    private Long taskId;

    /**
     * 签到天数奖励表id
     */
    @ApiModelProperty("签到天数奖励表id")
    private Long rewardId;

    /**
     * 签到奖励金币数量
     */
    @ApiModelProperty("签到奖励金币数量")
    private Integer goldNum;

    private static final long serialVersionUID = 1L;
}