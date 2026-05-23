package com.qiyoule.base.module.captcha.provider.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.qiyoule.base.module.captcha.config.BaseCaptchaConfig;
import com.qiyoule.base.module.captcha.domain.CaptchaConsumer;
import com.qiyoule.base.module.captcha.domain.OrderCaptcha;
import com.qiyoule.base.module.captcha.domain.query.OrderCaptchaQuery;
import com.qiyoule.base.module.captcha.provider.CaptchaProvider;
import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.base.module.captcha.util.ImageUtil;
import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.enums.CertificateTypeEnum;
import com.qiyoule.common.security.helper.CertificateHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.security.SecureRandom;
import java.util.*;
import java.util.List;

/**
 * <p>顺序验证码提供类</p>
 * <p>生成一张包含几个混乱标识图片和正确顺序的标识信息，用户通过正确顺序信息在混乱标识图片中标记处正确的顺序坐标，坐标顺序正确即可</p>
 * @author huwei
 * @date 2023/9/16 10:26
 */
@Slf4j
@Service
public class OrderCaptchaProvider implements CaptchaProvider<OrderCaptcha, OrderCaptchaQuery, BaseCaptchaConfig> {
    /**
     * 验证码记录对象
     */
    @Autowired
    private CaptchaRecorderService captchaRecorderService;

    /**
     * 默认验证码配置
     */
    private final BaseCaptchaConfig config = new BaseCaptchaConfig();

    /**
     * 点位宽限值
     */
    public static final Integer GRACE = 15;

    @Override
    public BaseCaptchaConfig getConfig() {
        return this.config;
    }

    /**
     * @param consumer 验证码消费者信息
     * @param config 验证码生成策略配置信息
     * @return
     */
    @Override
    public OrderCaptcha generate(CaptchaConsumer consumer, BaseCaptchaConfig config) {
        //随机生成内容和坐标
        String text = randomGenerateTextInBigLetter(4);
        List<ImageUtil.PointText> list = new ArrayList<>();
        for(int i = 0 ;i < text.length() ;++i){
            list.add(randomPointText(text.charAt(i) + "" ,config.getWidth() ,config.getHeight()));
        }
        // 创建一个 BufferedImage 对象
        BufferedImage image = ImageUtil.generateImageAndSetPointText(config.getWidth() ,config.getHeight() , list);
        //记录
        this.captchaRecorderService.record(consumer.getId() ,OrderCaptchaProvider.class.getSimpleName() ,list ,config.getTimeoutMillis());
        //返回结果
        return new OrderCaptcha().setOriginalImageBase64(ImageUtil.imageToBase64(image)).setOrderContents(text);
    }

    @Override
    public boolean valid(CaptchaConsumer consumer, OrderCaptchaQuery orderCaptchaQuery) {
        if(orderCaptchaQuery == null || CollectionUtil.isEmpty(orderCaptchaQuery.getOrders())){
            return false;
        }
        List<ImageUtil.PointText> pointTextList = this.captchaRecorderService.get(consumer.getId(),OrderCaptchaProvider.class.getSimpleName());
        if(CollectionUtil.isEmpty(pointTextList) || pointTextList.size() != orderCaptchaQuery.getOrders().size()){
            return false;
        }
        //验证
        for(int i = 0 ;i < pointTextList.size() ;++i){
            ImageUtil.PointText pointText = BeanUtil.toBean(pointTextList.get(i) ,ImageUtil.PointText.class);
            Point point = orderCaptchaQuery.getOrders().get(i);
            if(Math.abs(point.getX() - pointText.getX()) > GRACE || Math.abs(point.getY() - pointText.getY()) > GRACE){
                return false;
            }
        }
        //清理记录
        this.captchaRecorderService.remove(consumer.getId(),OrderCaptchaProvider.class.getSimpleName());
        return true;
    }

    @Override
    public String generateCertificate(CaptchaConsumer consumer, OrderCaptchaQuery orderCaptchaQuery) {
        Certificate c = new Certificate(CertificateTypeEnum.captcha.getName() ,consumer.getId() ,orderCaptchaQuery);
        return CertificateHelper.generate(c);
    }

    /**
     * 在限定的宽高中生成point text对象
     * @param text
     * @param width
     * @param height
     * @return
     */
    private ImageUtil.PointText randomPointText(String text ,int width ,int height) {
        SecureRandom secureRandom = new SecureRandom();
        //限定值范围，确保值在框内
        int x = secureRandom.nextInt(width - GRACE);
        int y = secureRandom.nextInt(height - GRACE) + GRACE;
        ImageUtil.PointText pointText = new ImageUtil.PointText();
        pointText.setText(text).setX(x).setY(y);
        return pointText;
    }

    /**
     * 随机从大写字母中生成指定长度的文本
     * @param length
     * @return
     */
    private String randomGenerateTextInBigLetter(int length) {
        final String template = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        if (length >= template.length()){
            return template;
        }
        StringBuilder builder = new StringBuilder();
        Map<String ,Object> temp = new HashMap<>(length);
        SecureRandom secureRandom = new SecureRandom();
        for(int i = 0 ;i < length ;++i){
            char c;
            //重复排除
            while (temp.containsKey((c = template.charAt(secureRandom.nextInt(template.length()))) + "")){ }
            temp.put(c +"",1);
            builder.append(c);
        }
        return builder.toString();
    }
}
