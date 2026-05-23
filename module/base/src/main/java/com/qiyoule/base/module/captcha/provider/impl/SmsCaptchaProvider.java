package com.qiyoule.base.module.captcha.provider.impl;

import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.properties.SmsCaptchaProperties;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.common.core.util.MapUtil;
import com.qiyoule.common.core.util.StringUtil;
import com.qiyoule.common.domain.message.query.SmsSendMessageQuery;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.common.web.result.ResultHelper;
import com.qiyoule.feign.application.message.SmsFeignService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Map;

/**
 * 短信验证码
 * @author huwei
 * @date 2023/9/27 14:08
 */
@Slf4j
@Service
public class SmsCaptchaProvider implements CaptchaProvider<String ,String , BaseCaptchaConfig> {

    @Autowired
    private SmsFeignService smsFeignService;

    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    @Autowired
    private SmsCaptchaProperties smsCaptchaProperties;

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
        String captcha = CaptchaUtil.intCoode(smsCaptchaProperties.getLength());
        String message = parseAndGetMessage(smsCaptchaProperties.getTemplate() ,captcha);
        SmsSendMessageQuery query = new SmsSendMessageQuery().setPhones(Arrays.asList(consumer.getId())).setMessage(message);
        Result result = this.smsFeignService.sendMessageAsync(query);
        ResultHelper.assertSuccess(result ,"发送失败");
        //缓存消息
        this.captchaRecorderService.record(consumer.getId() ,SmsCaptchaProvider.class.getSimpleName() ,captcha);
        return null;
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, String s) {
        String old = this.captchaRecorderService.get(consumer.getId(),SmsCaptchaProvider.class.getSimpleName());
        if(old == null || !old.equals(s)){
            return false;
        }
        this.captchaRecorderService.remove(consumer.getId(),SmsCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, String s) {
        Certificate c = new Certificate(CertificateTypeEnum.captchaSms.getName() ,consumer.getId() ,s);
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
