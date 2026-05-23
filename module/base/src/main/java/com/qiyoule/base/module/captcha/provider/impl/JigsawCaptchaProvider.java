package com.qiyoule.base.module.captcha.provider.impl;

import com.qiyoule.base.module.captcha.config.JigsawCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.domain.JigsawCaptcha;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.ImageUtil;
import com.qiyoule.base.module.captcha.util.JigsawCaptchaUtils;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.awt.image.BufferedImage;

/**
 * <p>拼图验证码提供类</p>
 * <p>生成一张缺失一部分的图片和一张缺失的图片，用户识别缺失位置并将缺失图片定位到图片缺失位置，位置正确即可</p>
 * @author huwei
 * @date 2023/9/16 10:26
 */
@Slf4j
@Service
public class JigsawCaptchaProvider implements CaptchaProvider<JigsawCaptcha, Point, JigsawCaptchaConfig> {
    /**
     * 验证码记录对象
     */
    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    /**
     * 坐标宽限值，即前端回传数字在正负值之内都算作成功
     */
    public static final Integer POINT_GRACE = 10;

    /**
     * 默认验证码配置
     */
    private final JigsawCaptchaConfig config = new JigsawCaptchaConfig();

    @Override
    public JigsawCaptchaConfig getConfig() {
        return this.config;
    }

    @Override
    public JigsawCaptcha generate(CaptchaConsumer consumer, JigsawCaptchaConfig config) {
        AssertUtil.isTrue(validImageWidthAndHeight(config.getWidth() ,config.getHeight()) ,ServiceRuntimeException.instance(ApiCodeHelper.USER.A0400().getCode() ,"宽度必须大于200，高度必须大于155"));
        //抠图图片
        BufferedImage jigsawImage = JigsawCaptchaUtils.randomGetSlidingBlockImage();
        AssertUtil.isNotNull(jigsawImage , ServiceRuntimeException.instance(ApiCodeHelper.SERVER.B0001().getCode() ,"生成验证码失败"));
        //原生图片
        BufferedImage originalImage = ImageUtil.generateImage(config.getWidth(), config.getHeight());
        //随机生成拼图坐标
        Point point = JigsawCaptchaUtils.generateJigsawPoint(originalImage.getWidth(), originalImage.getHeight(), jigsawImage.getWidth(), jigsawImage.getHeight());
        int x = (int) point.getX();
        int y = (int) point.getY();
        //生成新的拼图图像
        BufferedImage newJigsawImage = JigsawCaptchaUtils.pictureCut(originalImage ,jigsawImage ,x ,y);
        //缓存坐标
        this.captchaRecorderService.record(consumer.getId() ,JigsawCaptchaProvider.class.getSimpleName() ,point ,config.getTimeoutMillis());
        return new JigsawCaptcha()
                .setOriginalImageBase64(ImageUtil.imageToBase64(originalImage))
                .setJigsawImageBase64(ImageUtil.imageToBase64(newJigsawImage));
    }

    /**
     * <p>校验生成图片宽高</p>
     * <p>当前拼图验证码实现的特殊处理，限定了地图的宽高</p>
     * <p>基本原因：拼图有其大小，限定地图必须大于拼图大小</p>
     * @param width
     * @param height
     * @return
     */
    private boolean validImageWidthAndHeight(int width ,int height){
        final int fixedWidth = 200;
        final int fixedHeight = 155;
        return width >= fixedWidth && height >= fixedHeight;
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, Point point) {
        Point old = this.captchaRecorderService.get(consumer.getId(),JigsawCaptchaProvider.class.getSimpleName());
        //坐标校验
        if (old == null || Math.abs(old.getX() - point.getX()) > POINT_GRACE || old.getY() != point.getY()) {
            return false;
        }
        //清理记录
        this.captchaRecorderService.remove(consumer.getId(),JigsawCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, Point point) {
        String s = point.getX() + ":" + point.getY();
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,s);
        return CertificateHelper.generate(c);
    }

}
