package com.qiyoule.base.module.captcha.domain;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 拼图验证码结果类
 * @author huwei
 * @date 2023/9/16 10:54
 */
@Data
@Accessors(chain = true)
public class JigsawCaptcha {

    /**
     * 主图
     */
    private String originalImageBase64;

    /**
     * 缺失图片
     */
    private String jigsawImageBase64;

}
