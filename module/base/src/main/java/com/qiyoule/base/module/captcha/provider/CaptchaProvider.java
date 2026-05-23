package com.qiyoule.base.module.captcha.provider;

import com.qiyoule.base.module.captcha.config.CaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;

/**
 * <p>验证码提供者接口</p>
 * @author huwei
 * @date 2023/9/12 22:29
 */
public interface CaptchaProvider<R ,P ,C extends CaptchaConfig> {

    /**
     * 返回生成策略配置
     * @return 默认的生成策略配置
     */
    C getConfig();

    /**
     * 生成验证码
     * @param consumer 验证码消费信息
     * @return 验证码信息对象，由具体实现类确定
     */
    default R generate(CaptchaConsumer consumer){
        return generate(consumer ,getConfig());
    }

    /**
     * 根据指定的配置生成验证码
     * @param consumer 验证码消费者信息
     * @param config 验证码生成策略配置信息
     * @return 验证码信息对象，由具体实现类确定
     */
    R generate(CaptchaConsumer consumer ,C config);

    /**
     * 校验验证码
     * @param consumer 验证码消费者信息
     * @param p 验证码校验信息
     * @return true 校验通过；false 校验失败
     */
    boolean valid(CaptchaConsumer consumer ,P p);

    /**
     * 校验并生成校验通过的证书
     * @param consumer 验证码消费者信息
     * @param p 验证码校验信息
     * @return 通过证书： 有值，校验通过； 无值，校验失败
     */
    default String validAndGenerateCertificate(CaptchaConsumer consumer ,P p){
        return this.valid(consumer ,p) ? generateCertificate(consumer ,p) : null;
    }

    /**
     * 生成证书
     * @param consumer
     * @param p
     * @return
     */
    String generateCertificate(CaptchaConsumer consumer ,P p);
}
