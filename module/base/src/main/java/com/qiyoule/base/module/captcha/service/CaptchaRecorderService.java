package com.qiyoule.base.module.captcha.service;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.concurrent.TimeUnit;

/**
 * <p>验证码记录服务接口</p>
 * <p>约定验证码记录的方式</p>
 * @author huwei
 * @date 2023/9/16 10:09
 */
public interface CaptchaRecorderService {

    /**
     * 默认过期时间
     */
    long DEFAULT_TIMEOUT = TimeUnit.SECONDS.toMillis(300);

    /**
     * 默认过期次数
     */
    int DEFAULT_TIMEOUT_COUNT = 5;

    /**
     * 获取默认过期时间
     * @return
     */
    default long getDefaultTimeout(){
        return DEFAULT_TIMEOUT;
    }

    /**
     * 获取默认过期次数
     * @return
     */
    default int getDefaultTimeoutCount(){
        return DEFAULT_TIMEOUT_COUNT;
    }

    /**
     * 记录验证码
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @param t 验证码信息
     * @param <T>
     * @return
     */
    default <T> boolean record(String consumer ,String type , T t){
        return record(consumer ,type ,t ,getDefaultTimeout() ,getDefaultTimeoutCount());
    }

    /**
     * 记录验证码信息并设置默认过期次数
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @param t 验证码信息
     * @param timeoutMills 过期时间
     * @param <T>
     * @return
     */
    default <T> boolean record(String consumer ,String type, T t, long timeoutMills){
        return record(consumer ,type ,t ,timeoutMills ,getDefaultTimeoutCount());
    }

    /**
     * 记录验证码信息
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @param t 验证码信息
     * @param timeoutMills 过期时间
     * @param timeoutCount 过期次数
     * @param <T>
     * @return
     */
    default <T> boolean record(String consumer ,String type, T t, long timeoutMills, int timeoutCount){
        ContentWrapper<T> contentWrapper = new ContentWrapper<T>().setContent(t).setTimeoutMills(timeoutMills).setTimeoutCount(timeoutCount);
        return this.record(consumer ,type ,contentWrapper);
    }

    /**
     * 记录验证码信息
     * @param consumer
     * @param type 数据类型
     * @param contentWrapper
     * @param <T>
     * @return
     */
    <T> boolean record(String consumer ,String type, ContentWrapper<T> contentWrapper);

    /**
     * 删除验证码信息
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @return
     */
    boolean remove(String consumer ,String type);

    /**
     * 获取指定的验证码信息
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @param <T>
     * @return
     */
    <T> T get(String consumer ,String type);

    /**
     * 校验封装对象，判断数据是否已过期并获取验证码信息
     * @param consumer  验证码消费者信息
     * @param type 数据类型
     * @param contentWrapper 验证吗信息封装对象
     * @param <T>
     * @return
     */
    default <T> T validAndGet(String consumer ,String type, ContentWrapper<T> contentWrapper){
        if(contentWrapper == null){
            return null;
        }
        T t = contentWrapper.getContent();
        if(isTimeout(contentWrapper)){
            this.remove(consumer ,type);
            return null;
        }
        contentWrapper.setReadCount(contentWrapper.getReadCount() + 1);
        this.record(consumer ,type ,contentWrapper);
        return t;
    }

    /**
     * 获取指定的验证码信息，并删除记录
     * @param consumer 验证码消费者信息
     * @param type 数据类型
     * @param <T>
     * @return
     */
    default <T> T getAndRemove(String consumer ,String type){
        T t = get(consumer ,type);
        if(t != null){
            remove(consumer ,type);
        }
        return t;
    }

    /**
     * 内容是否过期
     * @param contentWrapper
     * @param <T>
     * @return
     */
    default <T> boolean isTimeout(ContentWrapper<T> contentWrapper){
        //过期判断
        if (contentWrapper.getTimeoutMills() != null && contentWrapper.getTimeoutMills() > 0){
            if(contentWrapper.getTimeoutMills() + contentWrapper.getStartTimeMills() < System.currentTimeMillis()){
                return true;
            }
        }
        //次数判断
        if(contentWrapper.getTimeoutCount() != null && contentWrapper.getTimeoutCount() > 0){
            if(contentWrapper.getReadCount() > contentWrapper.getTimeoutCount()){
                return true;
            }
        }
        return false;
    }

    /**
     * 内容封装类
     */
    @Data
    @Accessors(chain = true)
    class ContentWrapper<T>{
        /**
         * 开始时间戳
         */
        Long startTimeMills = System.currentTimeMillis();

        /**
         * 已读次数
         */
        Integer readCount = 0;

        /**
         * 过期次数
         */
        Integer timeoutCount;

        /**
         * 过期时间
         */
        Long timeoutMills;

        /**
         * 内容
         */
        T content;
    }
}
