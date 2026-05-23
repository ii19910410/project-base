package com.qiyoule.base.module.captcha.config;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * <p>基础验证码配置类</p>
 * <p>提供通用的验证码创建的基础数据和逻辑控制配置项</p>
 * @author huwei
 * @date 2023/9/14 22:33
 */
@Data
@Accessors(chain = true)
public class BaseCaptchaConfig implements CaptchaConfig{

    /**
     * 地区，可依据该值做国际化处理
     */
    protected String locale;

    /**
     * 背景颜色
     */
    protected String backgroundColor;

    /**
     * 内容颜色
     */
    protected String color;

    /**
     * 验证码长度
     */
    protected Integer length = 4;

    /**
     * 字符编码
     */
    protected String characterEncoding = "utf8";

    /**
     * <p>过期时间</p>
     * <p>单位毫秒</p>
     * <p>小于等于0，永不过期</p>
     */
    protected Long timeoutMillis = 0L;

    /**
     * 宽度
     */
    protected Integer width = 160;

    /**
     * 高度
     */
    protected Integer height = 80;

    /**
     * <p>模糊比率</p>
     * <p>默认为0.5,表示做半模糊处理</p>
     */
    protected Double fuzzyRate = 0.5;

    /**
     * <p>容易程度</p>
     * <p>验证码识别难度</p>
     * <p>默认1，表示最低难度</p>
     */
    protected Integer easyRate = 1;
}
