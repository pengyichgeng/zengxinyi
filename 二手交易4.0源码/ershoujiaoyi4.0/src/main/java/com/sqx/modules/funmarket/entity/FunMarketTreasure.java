package com.sqx.modules.funmarket.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("fun_market_treasure")
public class FunMarketTreasure implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("宝藏id")
    @TableId(value = "treasure_id", type = IdType.AUTO)
    private Long treasureId;

    @ApiModelProperty("品牌名称")
    private String brandName;

    @ApiModelProperty("商品名称")
    private String productName;

    @ApiModelProperty("商品图片")
    private String productImage;

    @ApiModelProperty("目标价格")
    private BigDecimal targetPrice;

    @ApiModelProperty("周期id")
    private Long cycleId;

    @ApiModelProperty("一等奖名额")
    private Integer firstPrizeCount;

    @ApiModelProperty("二等奖名额")
    private Integer secondPrizeCount;

    @ApiModelProperty("三等奖名额")
    private Integer thirdPrizeCount;

    @ApiModelProperty("一等奖积分")
    private Integer firstPrizePoints;

    @ApiModelProperty("二等奖积分")
    private Integer secondPrizePoints;

    @ApiModelProperty("三等奖积分")
    private Integer thirdPrizePoints;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endTime;

    @ApiModelProperty("状态 1进行中 2已结束")
    public static final Integer STATUS_ACTIVE = 1;
    public static final Integer STATUS_FINISHED = 2;
    private Integer status;

    @ApiModelProperty("描述")
    private String description;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
