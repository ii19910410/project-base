package com.qiyoule.base.module.captcha.controller.share;

import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.domain.query.SmsCaptchaQuery;
import com.qiyoule.base.module.captcha.provider.impl.SmsCaptchaProvider;
import com.qiyoule.base.module.captcha.util.CaptchaConsumerUtil;
import com.qiyoule.common.security.aop.CertificateValid;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.common.web.valid.ValidA;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 短信验证码开放接口
 * @author huwei
 * @date 2023/9/17 13:28
 */
@Api(tags = "短信验证码")
@RestController
@RequestMapping("/share/captcha/sms")
public class SmsCaptchaShareController {

    @Autowired
    private SmsCaptchaProvider smsCaptchaProvider;

    /**
     * 获取验证码
     */
    @CertificateValid(type="captcha")
    @ApiOperation("获取验证码")
    @PostMapping("/get")
    public Result get(@Validated @RequestBody SmsCaptchaQuery query) {
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getPhone() ,ClientContextHelper.getClientIp());
        this.smsCaptchaProvider.generate(consumer);
        return Result.success();
    }

    /**
     * 校验验证码
     */
    @ApiOperation("校验验证码")
    @PostMapping("/valid")
    public Result valid(@Validated(ValidA.class)@RequestBody SmsCaptchaQuery query){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getPhone() ,ClientContextHelper.getClientIp());
        boolean b = this.smsCaptchaProvider.valid(consumer ,query.getCaptcha());
        return Result.success(b);
    }

    /**
     * 校验验证码并获取证书
     */
    @ApiOperation("校验验证码")
    @PostMapping("/validAndGetCertificate")
    public Result validAndGetCertificate(@Validated(ValidA.class)@RequestBody SmsCaptchaQuery query){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(query.getPhone(),ClientContextHelper.getClientIp());
        String certificate = this.smsCaptchaProvider.validAndGenerateCertificate(consumer ,query.getCaptcha());
        return Result.success(certificate);
    }
}
