package com.sqx.modules.funmarket.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PriceCompareVo {

    @ApiModelProperty("品牌名称")
    private String brandName;

    @ApiModelProperty("商品名称")
    private String productName;

    @ApiModelProperty("商品图片")
    private String productImage;

    @ApiModelProperty("目标价格")
    private BigDecimal targetPrice;

    @ApiModelProperty("各超市价格列表")
    private List<SupermarketPrice> priceList;

    @Data
    public static class SupermarketPrice {
        @ApiModelProperty("用户id")
        private Long userId;

        @ApiModelProperty("用户名")
        private String userName;

        @ApiModelProperty("用户头像")
        private String avatar;

        @ApiModelProperty("超市名(来源店铺)")
        private String shopName;

        @ApiModelProperty("价格")
        private BigDecimal price;

        @ApiModelProperty("提交时间")
        private String createTime;
    }
}
