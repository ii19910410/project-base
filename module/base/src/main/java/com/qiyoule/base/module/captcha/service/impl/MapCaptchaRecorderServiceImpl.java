package com.qiyoule.base.module.captcha.service.impl;

import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

/**
 * 本地Map方式验证码消息记录,可作为实现的参考示例
 * @author huwei
 * @date 2023/9/16 10:15
 */
@Slf4j
@Service
@ConditionalOnMissingBean(value = CacheCaptchaRecorderServiceImpl.class)
public class MapCaptchaRecorderServiceImpl implements CaptchaRecorderService {

    /**
     * 缓存容器
     */
    private Map<String , CaptchaRecorderService.ContentWrapper> map = new HashMap<>();

    @Override
    public boolean record(String consumer,String type , ContentWrapper contentWrapper){
        this.map.put(consumer + type ,contentWrapper);
        return true;
    }

    @Override
    public boolean remove(String consumer ,String type) {
        map.remove(consumer + type);
        return true;
    }

    @Override
    public <T> T get(String consumer ,String type) {
        ContentWrapper<T> contentWrapper = map.get(consumer + type);
        return validAndGet(consumer ,type ,contentWrapper);
    }
}
