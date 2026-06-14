package com.sqx.modules.scFollow.entity;

import com.sqx.modules.app.entity.TbFootprint;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/10/11 9:36
 */
@Data
public class DateDataPair implements Serializable {

    @ApiModelProperty("日期")
    private LocalDate date;
    @ApiModelProperty("日期对应的数据")
    private List<TbFootprint> data;

    public DateDataPair(LocalDate date, List<TbFootprint> data) {
        this.date = date;
        this.data = data;
    }
}
