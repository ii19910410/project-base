package com.qiyoule.base.module.captcha.controller.share;

import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.domain.query.MailCaptchaQuery;
import com.qiyoule.base.module.captcha.provider.impl.MailCaptchaProvider;
import com.qiyoule.base.module.captcha.util.CaptchaConsumerUtil;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.common.web.valid.ValidA;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 邮件验证码开放接口
 * @author huwei
 * @date 2023/9/17 13:28
 */
@Api(tags = "邮件验证码")
@RestController
@RequestMapping("/share/captcha/mail")
public class MailCaptchaShareController {

    @Autowired
    private MailCaptchaProvider mailCaptchaProvider;

    /**
     * 获取验证码
     */
    @ApiOperation("获取验证码")
    @PostMapping("/get")
    public Result get(@Validated @RequestBody MailCaptchaQuery query) {
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getMail() ,ClientContextHelper.getClientIp());
        this.mailCaptchaProvider.generate(consumer);
        return Result.success();
    }

    /**
     * 校验验证码
     */
    @ApiOperation("校验验证码")
    @PostMapping("/valid")
    public Result valid(@Validated(ValidA.class)@RequestBody MailCaptchaQuery query){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getMail() ,ClientContextHelper.getClientIp());
        boolean b = this.mailCaptchaProvider.valid(consumer ,query.getCaptcha());
        return Result.success(b);
    }

    /**
     * 校验验证码并获取证书
     */
    @ApiOperation("校验验证码")
    @PostMapping("/validAndGetCertificate")
    public Result validAndGetCertificate(@Validated(ValidA.class)@RequestBody MailCaptchaQuery query){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getMail(),ClientContextHelper.getClientIp());
        String certificate = this.mailCaptchaProvider.validAndGenerateCertificate(consumer ,query.getCaptcha());
        return Result.success(certificate);
    }
}
