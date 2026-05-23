package com.qiyoule.message.module.mail.properties;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 邮件配置类型
 * @author huwei
 * @date 2023/9/27 10:24
 */
@Data
@Accessors(chain = true)
@Configuration
@ConfigurationProperties(prefix = "mail")
public class MailProperties {
    /**
     * 服务名称，示例：163
     */
    private String name;
    /**
     * 邮件服务器地址，示例：smtp.163.com
     */
    private String smtp;
    /**
     * 邮件服务器端口，示例： 465
     */
    private String port = "465";
    /**
     * 用户名
     */
    private String username;
    /**
     * 用户密码
     */
    private String password;
    /**
     * 发送方
     */
    private String fromAddress;

    /**
     * ssl
     */
    private boolean ssl = true;

    /**
     * 认证标识
     */
    private boolean auth = true;
}
