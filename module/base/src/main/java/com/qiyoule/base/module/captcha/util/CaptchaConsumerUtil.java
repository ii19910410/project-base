package com.qiyoule.base.module.captcha.util;

import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;

/**
 * 验证码消费者工具
 * @author huwei
 * @date 2023/9/17 13:39
 */
public class CaptchaConsumerUtil {

    /**
     * 创建验证码用户
     * @param id
     * @param ip
     * @return
     */
    public static CaptchaConsumer create(String id ,String ip){
        CaptchaConsumer consumer = new CaptchaConsumer();
        consumer.setIp(ip).setId(id);
        consumer.setRequestTimestamp(System.currentTimeMillis());
        return consumer;
    }
}
