package com.qiyoule.base.module.captcha.domain;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 顺序验证码结果类
 * @author huwei
 * @date 2023/9/16 10:54
 */
@Data
@Accessors(chain = true)
public class OrderCaptcha {

    /**
     * 混乱图片
     */
    private String originalImageBase64;

    /**
     * 顺序内容
     */
    private String orderContents;

}
