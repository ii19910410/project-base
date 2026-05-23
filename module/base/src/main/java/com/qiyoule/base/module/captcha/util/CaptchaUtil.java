package com.qiyoule.base.module.captcha.util;

import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.config.JigsawCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.query.ImageCaptchaBaseQuery;
import com.wf.captcha.base.Captcha;

import java.io.ByteArrayOutputStream;
import java.security.SecureRandom;
import java.util.Random;

/**
 * 验证码工具
 * @author huwei
 * @date 2023/9/16 21:10
 */
public class CaptchaUtil {

    /**
     * 生成指定长度的数值编码
     * @param length
     * @return
     */
    public static String intCoode(int length){
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for(int i = 0 ;i < length ;++i){
            sb.append(random.nextInt(9));
        }
        return sb.toString();
    }

    /**
     * 验证码转换结果内容为字节数组
     * @param captcha
     * @return
     */
    public static byte[] transformBytes(Captcha captcha){
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        captcha.out(bos);
        byte[] result = bos.toByteArray();
        try {
            bos.close();
        }catch (Exception e){}
        return result;
    }

    /**
     * 转验证码基础配置类
     * @param query
     * @return
     */
    public static BaseCaptchaConfig toBaseCaptchaConfig(ImageCaptchaBaseQuery query){
        BaseCaptchaConfig config = new BaseCaptchaConfig();
        if(query != null){
            if(query.getWidth() != null && query.getWidth() > 0){
                config.setWidth(query.getWidth());
            }
            if(query.getHeight() != null && query.getHeight() > 0){
                config.setHeight(query.getHeight());
            }
        }
        return config;
    }

    /**
     * 转拼图验证码配置类
     * @param query
     * @return
     */
    public static JigsawCaptchaConfig toJigsawCaptchaConfig(ImageCaptchaBaseQuery query){
        JigsawCaptchaConfig config = new JigsawCaptchaConfig();
        if(query != null){
            if(query.getWidth() != null && query.getWidth() > 0){
                config.setWidth(query.getWidth());
            }
            if(query.getHeight() != null && query.getHeight() > 0){
                config.setHeight(query.getHeight());
            }
        }
        return config;
    }
}
