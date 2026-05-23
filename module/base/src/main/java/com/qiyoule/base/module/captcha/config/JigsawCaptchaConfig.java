package com.qiyoule.base.module.captcha.config;

/**
 * 拼图验证码配置类，重新设置width和height字段的默认值，以满足拼图验证码生成器的要求
 * @author huwei
 * @date 2023/9/14 22:33
 */
public class JigsawCaptchaConfig extends BaseCaptchaConfig{

    {
        //默认设置
        width = 200;
        height = 155;
    }
}
