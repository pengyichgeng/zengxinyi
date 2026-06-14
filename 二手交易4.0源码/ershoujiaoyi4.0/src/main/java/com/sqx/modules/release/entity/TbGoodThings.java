package com.sqx.modules.release.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 分享好物表
 * @TableName tb_good_things
 */
@Data
public class TbGoodThings implements Serializable {
    /**
     * 主键id
     */
    @ApiModelProperty(value = "分享好物id")
    @TableId(value = "id",type = IdType.AUTO )
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id")
    private Long userId;

    /**
     * 好物名称
     */
    @ApiModelProperty(value = "好物名称")
    private String thingsName;

    /**
     * 好物图片
     */
    @ApiModelProperty(value = "好物图片")
    private String img;

    /**
     * 分享好物的地址
     */
    @ApiModelProperty(value = "分享好物的地址")
    private String address;

    /**
     * 好物描述
     */
    @ApiModelProperty(value = "好物描述")
    private String remark;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;

    private static final long serialVersionUID = 1L;
}