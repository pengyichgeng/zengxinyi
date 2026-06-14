package com.sqx.modules.sign.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 金币记录表
 * @TableName gold_records
 */
@Data
public class GoldRecords implements Serializable {
    /**
     * 
     */
    @ApiModelProperty("金币记录id")
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 金币：1增加  2减少
     */
    @ApiModelProperty("金币：1增加  2减少")
    private Integer goldChange;

    /**
     * 金币变化原因
     */
    @ApiModelProperty("金币变化原因")
    private String remark;

    /**
     * 关联id，比如邀请好友，买卖商品，发布商品等id
     */
    @ApiModelProperty("关联id，比如邀请好友，买卖商品，发布商品等id")
    private Long relatedId;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    /**
     * 金币数
     */
    @ApiModelProperty("金币数")
    private Integer goldCoins;

    /**
     * 用户名
     */
    @TableField(exist = false)
    @ApiModelProperty("用户名")
    private String userName;

    /**
     * 手机号
     */
    @TableField(exist = false)
    @ApiModelProperty("手机号")
    private String phone;

    @TableField(exist = false)
    @ApiModelProperty("开始时间")
    private String startTime;

    @TableField(exist = false)
    @ApiModelProperty("结束时间")
    private String endTime;

    @TableField(exist = false)
    @ApiModelProperty("用户头像")
    private String avatar;

    private static final long serialVersionUID = 1L;
}