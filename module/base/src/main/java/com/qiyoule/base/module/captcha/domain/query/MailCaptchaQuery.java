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
@ApiModel("邮箱参数")
@Data
@Accessors(chain = true)
public class MailCaptchaQuery {
    /**
     * 邮箱
     */
    @ApiModelProperty(name = "邮箱" ,required = true)
    @Pattern(regexp = "[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?",message = "{MailCaptchaQuery.mail.pattern}")
    @NotNull(message = "{MailCaptchaQuery.mail}")
    private String mail;

    /**
     * 验证码
     */
    @ApiModelProperty(name = "验证码")
    @NotNull(message = "{MailCaptchaQuery.captcha}" ,groups = {ValidA.class})
    private String captcha;
}
