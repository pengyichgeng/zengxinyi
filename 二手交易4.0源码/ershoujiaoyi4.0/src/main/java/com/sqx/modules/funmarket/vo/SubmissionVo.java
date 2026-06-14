package com.sqx.modules.funmarket.vo;

import com.sqx.modules.funmarket.entity.FunMarketSubmission;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class SubmissionVo extends FunMarketSubmission {

    @ApiModelProperty("用户排名")
    private Integer rank;
}
