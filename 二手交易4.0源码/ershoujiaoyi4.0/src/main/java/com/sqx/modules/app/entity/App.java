package com.sqx.modules.app.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 广告位
 */
@Data
@TableName("app")
public class App implements Serializable {
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "app主键id")
    private Long id;

    @ApiModelProperty(value = "创建时间")
    private String createAt;

    @ApiModelProperty(value = "安卓地址")
    private String androidWgtUrl;

    @ApiModelProperty(value = "苹果地址")
    private String iosWgtUrl;

    @ApiModelProperty(value = "统一地址")
    private String wgtUrl;

    @ApiModelProperty(value = "安卓版本号")
    private String version;

    @ApiModelProperty(value = "苹果版本")
    private String iosVersion;

    @ApiModelProperty(value = "升级方式")
    private String method;

    @ApiModelProperty(value = "升级描述")
    private String des;

}

