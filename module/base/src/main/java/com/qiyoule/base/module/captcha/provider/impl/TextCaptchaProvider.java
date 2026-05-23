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
import com.wf.captcha.ChineseCaptcha;
import com.wf.captcha.ChineseGifCaptcha;
import com.wf.captcha.GifCaptcha;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>文本类证码提供类</p>
 * <p>生成包含一段文本的图片格式的验证码，用户识别图片中包含的文本即可</p>
 * @author huwei
 * @date 2023/9/16 10:26
 */
@Slf4j
@Service
public class TextCaptchaProvider implements CaptchaProvider<byte[] ,String , BaseCaptchaConfig> {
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
        Captcha captcha = i18n(consumer ,config);

        //记录
        String text = captcha.text();
        this.captchaRecorderService.record(consumer.getId() ,TextCaptchaProvider.class.getSimpleName() ,text ,config.getTimeoutMillis());

        //返回结果
        return CaptchaUtil.transformBytes(captcha);
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, String s) {
        String old = this.captchaRecorderService.get(consumer.getId(),TextCaptchaProvider.class.getSimpleName());
        if(StrUtil.isBlank(old) || !old.equals(s)){
            return false;
        }
        //清理记录
        this.captchaRecorderService.remove(consumer.getId(),TextCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, String s) {
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,s);
        return CertificateHelper.generate(c);
    }

    private Captcha i18n(CaptchaConsumer consumer ,BaseCaptchaConfig config){
        if(StrUtil.isBlank(config.getLocale())){
            if(config.getEasyRate() <= 1){
                return new ChineseCaptcha(config.getWidth() ,config.getHeight());
            }else{
                return new ChineseGifCaptcha(config.getWidth() ,config.getHeight());
            }
        }else{
            if(config.getEasyRate() <= 1){
                return new SpecCaptcha(config.getWidth() ,config.getHeight());
            }else{
                return new GifCaptcha(config.getWidth() ,config.getHeight());
            }
        }
    }
}
