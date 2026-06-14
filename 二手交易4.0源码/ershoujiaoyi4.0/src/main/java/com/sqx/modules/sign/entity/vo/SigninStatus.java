package com.sqx.modules.sign.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/7/5 13:29
 */
@Data
public class SigninStatus implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 日期
     */
    @ApiModelProperty(value = "日期")
    private LocalDate date;

    /**
     * 连续签到天数
     */
    @ApiModelProperty(value = "连续签到天数")
    private Integer consecutiveDays;

    /**
     * 签到状态
     */
    @ApiModelProperty(value = "签到状态")
    private Integer signStatus;

    /**
     * 签到的对应奖励的金币数
     */
    @ApiModelProperty(value = "签到的对应奖励的金币数")
    private Integer goldNum;
}
