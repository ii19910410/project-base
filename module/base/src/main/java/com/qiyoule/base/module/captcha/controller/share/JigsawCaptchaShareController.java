package com.qiyoule.base.module.captcha.controller.share;

import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.domain.JigsawCaptcha;
import com.qiyoule.base.module.captcha.domain.query.ImageCaptchaBaseQuery;
import com.qiyoule.base.module.captcha.provider.impl.JigsawCaptchaProvider;
import com.qiyoule.base.module.captcha.util.CaptchaConsumerUtil;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.web.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.awt.*;

/**
 * 拼图验证码开放接口
 * @author huwei
 * @date 2023/9/17 13:28
 */
@Api(tags = "拼图验证码")
@RestController
@RequestMapping("/share/captcha/jigsaw")
public class JigsawCaptchaShareController {

    @Autowired
    private JigsawCaptchaProvider jigsawCaptchaProvider;

    /**
     * 获取验证码Base64格式
     */
    @ApiOperation("获取验证码Base64")
    @PostMapping("/getBase64")
    public Result getBase64(@Validated @RequestBody ImageCaptchaBaseQuery query) {
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        JigsawCaptcha jigsawCaptcha = this.jigsawCaptchaProvider.generate(consumer , CaptchaUtil.toJigsawCaptchaConfig(query));
        return Result.success(jigsawCaptcha);
    }

    /**
     * 校验验证码
     */
    @ApiOperation("校验验证码")
    @PostMapping("/valid")
    public Result valid(@RequestParam int x, @RequestParam int y){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        boolean b = this.jigsawCaptchaProvider.valid(consumer ,new Point(x ,y));
        return Result.success(b);
    }

    /**
     * 校验验证码并获取证书
     */
    @ApiOperation("校验验证码")
    @PostMapping("/validAndGetCertificate")
    public Result validAndGetCertificate(@RequestParam int x,@RequestParam int y){
        CaptchaConsumer consumer = CaptchaConsumerUtil.create(ClientContextHelper.getClientInfo().getId().toString()  ,ClientContextHelper.getClientIp());
        String certificate = this.jigsawCaptchaProvider.validAndGenerateCertificate(consumer ,new Point(x ,y));
        return Result.success(certificate);
    }
}
