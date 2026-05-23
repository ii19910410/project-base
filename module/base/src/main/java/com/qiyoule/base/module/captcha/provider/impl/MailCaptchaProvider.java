package com.qiyoule.base.module.captcha.provider.impl;

import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.properties.MailCaptchaProperties;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.common.core.util.MapUtil;
import com.qiyoule.common.core.util.StringUtil;
import com.qiyoule.common.domain.message.query.MailQuery;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.common.web.result.ResultHelper;
import com.qiyoule.feign.application.message.MailFeignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 邮件验证码
 * @author huwei
 * @date 2023/9/27 14:08
 */
@Slf4j
@Service
public class MailCaptchaProvider implements CaptchaProvider<String ,String , BaseCaptchaConfig> {

    @Autowired
    private MailFeignService mailFeignService;

    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    @Autowired
    private MailCaptchaProperties mailCaptchaProperties;

    /**
     * 消息模板验证码字段名
     */
    private static final String TEMPLATE_CAPTCHA_NAME = "captcha";
    /**
     * 消息模板动态变量前缀
     */
    private static final Character[] TEMPALTE_REPLANCHE_PREFIX = {'{'};
    /**
     * 消息模板动态变量后缀
     */
    private static final Character[] TEMPLATE_REPLANCHE_SUFFIX = {'}'};

    /**
     * 默认验证码配置
     */
    private final BaseCaptchaConfig config = new BaseCaptchaConfig();

    @Override
    public BaseCaptchaConfig getConfig() {
        return config;
    }

    @Override
    public String generate(CaptchaConsumer consumer, BaseCaptchaConfig config) {
        String captcha = CaptchaUtil.intCoode(mailCaptchaProperties.getLength());
        String message = parseAndGetMessage(mailCaptchaProperties.getTemplate() ,captcha);
        MailQuery query = new MailQuery().setMail(consumer.getId()).setTitle(mailCaptchaProperties.getTitle()).setContent(message);
        Result result = this.mailFeignService.send(query);
        ResultHelper.assertSuccess(result ,"发送失败");
        //缓存消息
        this.captchaRecorderService.record(consumer.getId() ,MailCaptchaProvider.class.getSimpleName() ,captcha);
        return null;
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, String s) {
        String old = this.captchaRecorderService.get(consumer.getId(),MailCaptchaProvider.class.getSimpleName());
        if(old == null || !old.equals(s)){
            return false;
        }
        this.captchaRecorderService.remove(consumer.getId(),MailCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, String s) {
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,s);
        return CertificateHelper.generate(c);
    }

    /**
     * 解析替换模板并获取替换后的消息
     * @param template
     * @param captcha
     * @return
     */
    private String parseAndGetMessage(String template ,String captcha){
        Map<String ,Object> map = MapUtil.builder().put(TEMPLATE_CAPTCHA_NAME ,captcha).build();
        return StringUtil.replacePlaceholder(template ,map ,TEMPALTE_REPLANCHE_PREFIX ,TEMPLATE_REPLANCHE_SUFFIX);
    }
}
