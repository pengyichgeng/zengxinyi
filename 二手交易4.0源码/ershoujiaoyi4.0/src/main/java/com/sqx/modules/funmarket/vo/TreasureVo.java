package com.sqx.modules.funmarket.vo;

import com.sqx.modules.funmarket.entity.FunMarketTreasure;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class TreasureVo extends FunMarketTreasure {

    @ApiModelProperty("已参与人数")
    private Integer participantCount;

    @ApiModelProperty("一等奖剩余名额")
    private Integer firstPrizeRemain;

    @ApiModelProperty("二等奖剩余名额")
    private Integer secondPrizeRemain;

    @ApiModelProperty("三等奖剩余名额")
    private Integer thirdPrizeRemain;
}
