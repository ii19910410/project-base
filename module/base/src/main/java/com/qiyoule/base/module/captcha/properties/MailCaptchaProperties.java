package com.qiyoule.base.module.captcha.properties;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 邮件验证码配置类
 * @author huwei
 * @date 2023/9/27 14:54
 */
@Data
@Accessors(chain = true)
@Configuration
@ConfigurationProperties(prefix = "captcha.mail")
public class MailCaptchaProperties {

    /**
     * 邮件标题
     */
    private String title;

    /**
     * 消息模板
     */
    private String template;

    /**
     * 长度
     */
    private int length = 4;
}
