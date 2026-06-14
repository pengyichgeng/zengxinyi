package com.sqx.modules.search.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("search")
public class Search implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 搜索id
     */
    @TableId(type = IdType.AUTO)
    @ApiModelProperty("搜索id")
    private Long searchId;
    /**
     * 搜索名称
     */
    @ApiModelProperty("搜索名称")
    private String searchName;
    /**
     * 用户
     */
    @ApiModelProperty("用户")
    private Long userId;
    /**
     * 1服务 2店铺
     */
    @ApiModelProperty("1服务 2店铺")
    private Integer type;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @TableField("update_time")
    private Date updateTime;

    public Search() {
    }
}
