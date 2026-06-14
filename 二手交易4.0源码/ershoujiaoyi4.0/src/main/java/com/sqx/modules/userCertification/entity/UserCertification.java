package com.sqx.modules.userCertification.entity;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.annotation.IdType;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import java.io.Serializable;
import io.swagger.annotations.ApiModelProperty;
import java.time.LocalDateTime;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 实名认证
 *
 * @author wuChang
 * @since 2024-05-29
 */
@Data
@TableName("user_certification")
public class UserCertification implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户实名认证id
     */
    @ApiModelProperty("用户实名认证id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 身份证正面照片
     */
    @ApiModelProperty("身份证正面照片")
    private String idCardFront;

    /**
     * 身份证反面照片
     */
    @ApiModelProperty("身份证反面照片")
    private String idCardVerso;

    /**
     * 真实姓名
     */
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    private String idNumber;

    /**
     * 0待审核 1已通过 2未通过
     */
    @ApiModelProperty("0待审核 1已通过 2未通过")
    private Integer status;

    /**
     * 审核原因
     */
    @ApiModelProperty("审核原因")
    private String remark;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 审核时间
     */
    @ApiModelProperty("审核时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime auditTime;

    /**
     * 用户昵称
     */
    @TableField(exist = false)
    private String userName;
    /**
     * 用户昵称
     */
    @TableField(exist = false)
    private String phone;

    /**
     * 任务表id
     */
    @ApiModelProperty("任务表id")
    private Long taskId;

    /**
     * 是否可以再次提交：0可以  1不可以
     */
    @ApiModelProperty("是否可以再次提交：0可以  1不可以")
    private Integer isSubmit;
}
