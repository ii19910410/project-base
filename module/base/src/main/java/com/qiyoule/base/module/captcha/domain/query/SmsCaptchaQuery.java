package com.qiyoule.base.module.captcha.domain.query;

import com.qiyoule.common.web.valid.ValidA;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

/**
 * 短信参数
 * @author huwei
 * @date 2023/9/23 21:12
 */
@ApiModel("短信参数")
@Data
@Accessors(chain = true)
public class SmsCaptchaQuery {
    /**
     * 目标手机
     */
    @ApiModelProperty(name = "手机号码" ,required = true)
    @Pattern(regexp = "^1[3456789]\\d{9}$",message = "{SmsCaptchaQuery.phone.pattern}")
    @NotNull(message = "{SmsCaptchaQuery.phone}")
    private String phone;

    /**
     * 验证码
     */
    @ApiModelProperty(name = "验证码")
    @NotNull(message = "{SmsCaptchaQuery.captcha}" ,groups = {ValidA.class})
    private String captcha;
}
