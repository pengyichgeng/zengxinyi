package com.sqx.modules.funmarket.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("fun_market_submission")
public class FunMarketSubmission implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("提交id")
    @TableId(value = "submission_id", type = IdType.AUTO)
    private Long submissionId;

    @ApiModelProperty("宝藏id")
    private Long treasureId;

    @ApiModelProperty("用户id")
    private Long userId;

    @ApiModelProperty("提交类型 1标准3张 2懒人1张")
    private Integer submitType;

    @ApiModelProperty("店铺图片")
    private String shopImage;

    @ApiModelProperty("商品图片")
    private String productImage;

    @ApiModelProperty("价格图片")
    private String priceImage;

    @ApiModelProperty("小票图片")
    private String receiptImage;

    @ApiModelProperty("审核状态 0待审核 1通过 2未通过 3存疑")
    private Integer verifyStatus;

    @ApiModelProperty("AI置信度")
    private BigDecimal aiConfidence;

    @ApiModelProperty("AI结果(JSON)")
    private String aiResult;

    @ApiModelProperty("AI原因")
    private String aiReason;

    @ApiModelProperty("管理员备注")
    private String adminRemark;

    @ApiModelProperty("奖项等级 1一等 2二等 3三等")
    private Integer prizeLevel;

    @ApiModelProperty("获得积分")
    private Integer pointsAwarded;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    @ApiModelProperty("用户名")
    @TableField(exist = false)
    private String userName;

    @ApiModelProperty("用户头像")
    @TableField(exist = false)
    private String avatar;

    @ApiModelProperty("宝藏名称")
    @TableField(exist = false)
    private String treasureName;

    @ApiModelProperty("品牌名称")
    @TableField(exist = false)
    private String brandName;

    @ApiModelProperty("商品图片")
    @TableField(exist = false)
    private String treasureProductImage;
}
