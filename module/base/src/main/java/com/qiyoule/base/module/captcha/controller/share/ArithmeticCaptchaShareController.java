package com.qiyoule.base.module.captcha.controller.share;

import cn.hutool.core.codec.Base64Encoder;
import com.qiyoule.base.module.captcha.domain.query.ImageCaptchaBaseQuery;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.web.helper.ResponseContextHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.provider.impl.ArithmeticCaptchaProvider;
import com.qiyoule.base.module.captcha.util.CaptchaConsumerUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

/**
 * 计算验证码开放接口
 * @author huwei
 * @date 2023/9/17 13:28
 */
@Api(tags = "计算验证码")
@RestController
@RequestMapping("/share/captcha/arithmetic")
public class ArithmeticCaptchaShareController {

    @Autowired
    private ArithmeticCaptchaProvider arithmeticCaptchaProvider;

    /**
     * 获取验证码
     */
    @ApiOperation("获取验证码")
    @PostMapping("/get")
    public void get(@Validated @RequestBody ImageCaptchaBaseQuery query) throws IOException {
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        byte[] bytes = this.arithmeticCaptchaProvider.generate(consumer, CaptchaUtil.toBaseCaptchaConfig(query));
        ResponseContextHelper.writeAndClose(bytes);
    }


    /**
     * 获取验证码Base64格式
     */
    @ApiOperation("获取验证码Base64")
    @PostMapping("/getBase64")
    public Result getBase64(@Validated @RequestBody ImageCaptchaBaseQuery query) {
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        byte[] bytes = this.arithmeticCaptchaProvider.generate(consumer , CaptchaUtil.toBaseCaptchaConfig(query));
        return Result.success(Base64Encoder.encode(bytes));
    }

    /**
     * 校验验证码
     */
    @ApiOperation("校验验证码")
    @PostMapping("/valid")
    public Result valid(@RequestParam String value){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        boolean b = this.arithmeticCaptchaProvider.valid(consumer ,value);
        return Result.success(b);
    }

    /**
     * 校验验证码并获取证书
     */
    @ApiOperation("校验验证码")
    @PostMapping("/validAndGetCertificate")
    public Result validAndGetCertificate(@RequestParam String value){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        String certificate = this.arithmeticCaptchaProvider.validAndGenerateCertificate(consumer ,value);
        return Result.success(certificate);
    }
}
