package com.qiyoule.base.module.captcha.provider.impl;

import cn.hutool.core.codec.Base64Encoder;
import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.CaptchaUtil;
import com.qiyoule.base.module.captcha.util.ImageUtil;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.Random;


/**
 * <p>旋转验证码提供类</p>
 * <p>生成一张已被旋转颠倒的图片，用户识别并还原为正向图片，上传正向后的旋转度数，度数正确即可</p>
 * @author huwei
 * @date 2023/9/16 10:26
 */
@Slf4j
@Service
public class RotationCaptchaProvider implements CaptchaProvider<byte[], Integer, BaseCaptchaConfig> {
    /**
     * 验证码记录对象
     */
    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    /**
     * 最大旋转度数
     */
    private static final int MAX_ANGLE = 350;

    /**
     * 最小旋转度数
     */
    private static final int MIN_ANGLE = 10;

    /**
     * 旋转宽限值，即前端回传数字在正负值之内都算作成功
     */
    public static final Integer ANGLE_GRACE = 10;

    /**
     * 默认验证码配置
     */
    private final BaseCaptchaConfig config = new BaseCaptchaConfig();

    @Override
    public BaseCaptchaConfig getConfig() {
        return this.config;
    }

    @Override
    public byte[] generate(CaptchaConsumer consumer, BaseCaptchaConfig config) {
        Captcha captcha = new SpecCaptcha(config.getWidth() ,config.getHeight() ,1);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(CaptchaUtil.transformBytes(captcha));
        BufferedImage originalImage = null;
        try {
            originalImage = ImageIO.read(byteArrayInputStream);
            System.out.println(Base64Encoder.encode(ImageUtil.imageToByteArray(originalImage)));
            byteArrayInputStream.close();
        }catch (IOException e){
            throw ServiceRuntimeException.instance(ApiCodeHelper.SERVER.B0001().getCode() ,"生成验证码失败");
        }
        int angle = new Random().nextInt(MAX_ANGLE - MIN_ANGLE) + MIN_ANGLE;
        BufferedImage r = ImageUtil.rotateImage(originalImage ,angle);
        System.err.println(angle);
        //记录
        this.captchaRecorderService.record(consumer.getId() ,RotationCaptchaProvider.class.getSimpleName() ,angle ,config.getTimeoutMillis());

        return ImageUtil.imageToByteArray(r);
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, Integer angle) {
        Integer old = this.captchaRecorderService.get(consumer.getId(),RotationCaptchaProvider.class.getSimpleName() );
        if(old == null || old + ANGLE_GRACE < angle || old - ANGLE_GRACE > angle){
            return false;
        }
        this.captchaRecorderService.remove(consumer.getId(),RotationCaptchaProvider.class.getSimpleName() );
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, Integer integer) {
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,integer);
        return CertificateHelper.generate(c);
    }

}
