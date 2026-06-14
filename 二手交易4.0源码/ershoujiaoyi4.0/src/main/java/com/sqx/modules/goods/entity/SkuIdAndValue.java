package com.sqx.modules.goods.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/10/16 16:57
 */
@Data
public class SkuIdAndValue {

    @ApiModelProperty(value = "商品规格id")
    private Long skuId;

    @ApiModelProperty(value = "商品规格的值")
    private String skuValue;
}
