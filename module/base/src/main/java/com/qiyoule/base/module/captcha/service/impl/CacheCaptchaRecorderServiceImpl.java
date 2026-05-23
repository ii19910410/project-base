package com.qiyoule.base.module.captcha.service.impl;

import com.qiyoule.base.module.captcha.service.CaptchaRecorderService;
import com.qiyoule.plugs.cache.service.impl.SecondLevelCacheService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 缓存类验证码信息记录类
 * <p>使用缓存技术缓存信息</p>
 * @author huwei
 * @date 2023/9/16 10:15
 */
@Slf4j
@Primary
@Service
@ConditionalOnProperty(value = "cache.second-level")
public class CacheCaptchaRecorderServiceImpl implements CaptchaRecorderService {

    @Autowired(required = false)
    private SecondLevelCacheService secondLevelCacheService;

    /**
     * 最小缓存过期时间
     */
    private static final long TIMEOUT_MILLISECONDS_MIN_VALUE = 1000;

    @Override
    public <T> boolean record(String consumer ,String type , ContentWrapper<T> contentWrapper) {
        if(contentWrapper.getTimeoutMills() < TIMEOUT_MILLISECONDS_MIN_VALUE){
            this.secondLevelCacheService.put(consumer ,contentWrapper ,this.getClass().getSimpleName(),type);
        }else{
            this.secondLevelCacheService.put(TimeUnit.MILLISECONDS.toSeconds(contentWrapper.getTimeoutMills()) ,consumer ,contentWrapper ,this.getClass().getSimpleName(),type);
        }
        return true;
    }

    @Override
    public boolean remove(String consumer ,String type) {
        this.secondLevelCacheService.remove(consumer ,this.getClass().getSimpleName(),type );
        return true;
    }

    @Override
    public <T> T get(String consumer ,String type) {
        ContentWrapper<T> contentWrapper = this.secondLevelCacheService.get(consumer  ,this.getClass().getSimpleName(),type);
        return validAndGet(consumer ,type ,contentWrapper);
    }
}
