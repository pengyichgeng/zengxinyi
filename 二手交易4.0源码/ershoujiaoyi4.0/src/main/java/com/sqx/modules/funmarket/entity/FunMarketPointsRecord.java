package com.sqx.modules.funmarket.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("fun_market_points_record")
public class FunMarketPointsRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("记录id")
    @TableId(value = "record_id", type = IdType.AUTO)
    private Long recordId;

    @ApiModelProperty("用户id（建议添加数据库索引）")
    // 建议执行: CREATE INDEX idx_points_record_userId ON fun_market_points_record(user_id);
    private Long userId;

    @ApiModelProperty("来源")
    private String source;

    @ApiModelProperty("积分变化")
    private Integer pointsChange;

    @ApiModelProperty("变化后积分")
    private Integer pointsAfter;

    @ApiModelProperty("奖项等级 1一等 2二等 3三等")
    private Integer prizeLevel;

    @ApiModelProperty("提交id")
    private Long submissionId;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime = LocalDateTime.now();

    @ApiModelProperty("用户名")
    @TableField(exist = false)
    private String userName;

    @ApiModelProperty("用户头像")
    @TableField(exist = false)
    private String avatar;
}
