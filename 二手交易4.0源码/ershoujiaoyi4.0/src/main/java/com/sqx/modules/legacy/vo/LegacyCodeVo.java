package com.sqx.modules.legacy.vo;

import com.sqx.modules.legacy.entity.LegacyCode;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class LegacyCodeVo extends LegacyCode {

    @ApiModelProperty("拥有者昵称")
    private String ownerNickname;

    @ApiModelProperty("商品名")
    private String goodName;

    @ApiModelProperty("商品图")
    private String coverImg;

    @ApiModelProperty("传承链列表")
    private List<LegacyChainVo> chainList;

    @ApiModelProperty("更早的传承记录数（折叠）")
    private Integer collapsedCount;
}
