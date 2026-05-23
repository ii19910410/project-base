package com.qiyoule.message.module.sms.service;

import java.util.Arrays;
import java.util.List;

/**
 * 短信接口
 * @author huwei
 * @date 2023/9/23 9:36
 */
public interface SmsService {
    /**
     * 刷新配置
     */
    void refreshConfig();

    /**
     * 发送消息
     * @param phone
     * @param message
     */
    default void sendMessage(String phone ,String message){
        sendMessage(Arrays.asList(phone) ,message);
    }

    /**
     * 批量发送消息
     * @param phoneList
     * @param message
     */
    void sendMessage(List<String> phoneList , String message);

    /**
     * 异步发送消息
     * @param phone
     * @param message
     */
    default void sendMessageAsync(String phone ,String message){
        sendMessageAsync(Arrays.asList(phone) ,message);
    }

    /**
     * 异步批量发送消息
     * @param phoneList
     * @param message
     */
    void sendMessageAsync(List<String> phoneList , String message);
}
