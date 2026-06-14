package com.sqx.modules.funmarket.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class PointsRankVo {

    @ApiModelProperty("排名")
    private Integer rank;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("用户头像")
    private String avatar;

    @ApiModelProperty("积分余额")
    private Integer balance;

    @ApiModelProperty("累计获得积分")
    private Integer totalEarned;
}
