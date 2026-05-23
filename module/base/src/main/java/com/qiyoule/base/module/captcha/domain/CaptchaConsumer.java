package com.qiyoule.base.module.captcha.domain;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 验证码消费者信息类
 * @author huwei
 * @date 2023/9/16 9:53
 */
@Data
@Accessors(chain = true)
public class CaptchaConsumer {

    /**
     * 消费者唯一标识
     */
    private String id;

    /**
     * 消费者ip地址
     */
    private String ip;

    /**
     * 请求时间
     */
    private long requestTimestamp;
}
