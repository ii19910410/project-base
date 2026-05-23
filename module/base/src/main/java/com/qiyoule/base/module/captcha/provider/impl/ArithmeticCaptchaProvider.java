package com.qiyoule.base.module.captcha.provider.impl;

import cn.hutool.core.util.StrUtil;
import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.wf.captcha.ArithmeticCaptcha;
import com.wf.captcha.base.Captcha;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>计算验证码提供类</p>
 * <p>生成包含一串算式的图片格式的验证码，用户识别图片中包含的算式并计算算式值，值正确即可</p>
 * <p>实现时考虑不同用户的文化程度，算式应该常见和简单，可通过不同地区将算式字符修改为对应地区字符以增加机器识别难度</p>
 * @author huwei
 * @date 2023/9/16 10:26
 */
@Slf4j
@Service
public class ArithmeticCaptchaProvider implements CaptchaProvider<byte[] ,String , BaseCaptchaConfig> {
    /**
     * 验证码记录对象
     */
    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    /**
     * 默认验证码配置
     */
    private final BaseCaptchaConfig config = new BaseCaptchaConfig();

    @Override
    public BaseCaptchaConfig getConfig() {
        return this.config;
    }

    @Override
    public byte[] generate(CaptchaConsumer consumer, BaseCaptchaConfig config) {
        Captcha captcha = new ArithmeticCaptcha(config.getWidth() ,config.getHeight());

        //记录
        String text = captcha.text();
        this.captchaRecorderService.record(consumer.getId() ,ArithmeticCaptchaProvider.class.getSimpleName() ,text ,config.getTimeoutMillis());

        //返回结果
        return CaptchaUtil.transformBytes(captcha);
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, String s) {
        String old = this.captchaRecorderService.get(consumer.getId(),ArithmeticCaptchaProvider.class.getSimpleName());
        if(StrUtil.isBlank(old) || !old.equals(s)){
            return false;
        }
        //清理记录
        this.captchaRecorderService.remove(consumer.getId(),ArithmeticCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, String s) {
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,s);
        return CertificateHelper.generate(c);
    }
}
