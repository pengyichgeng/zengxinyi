package com.sqx.modules.scTableColumn.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
public class JsonRootBean implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("分类id")
    private Long typeId;
    @ApiModelProperty("业务字段实体")
    private List<ColumnData> columnData;
    @ApiModelProperty("编号id")
    private Long columnId;
    @ApiModelProperty("创建时间")
    private Date createTime;
    @ApiModelProperty("修改时间")
    private Date updateTime;
}
