package com.sqx.modules.legacy.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class LegacyChainVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    private Long id;

    @ApiModelProperty("拥有者昵称")
    private String ownerNickname;

    @ApiModelProperty("是否匿名 0否 1是")
    private Integer isAnonymous;

    @ApiModelProperty("传承故事")
    private String story;

    @ApiModelProperty("留言")
    private String message;

    @ApiModelProperty("第几任")
    private Integer sequence;

    @ApiModelProperty("解锁时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime unlockTime;
}
