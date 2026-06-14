package com.sqx.modules.sign.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 签到天数奖励表
 * @TableName tb_signin_reward
 */
@Data
public class TbSigninReward implements Serializable {
    /**
     * 主键id
     */
    @ApiModelProperty("主键id")
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 连续签到的天数
     */
    @ApiModelProperty("连续签到的天数")
    private Long consecutiveDays;

    /**
     * 对应奖励的金币数
     */
    @ApiModelProperty("对应的奖励的金币数")
    private Integer goldCoins;

    private static final long serialVersionUID = 1L;
}