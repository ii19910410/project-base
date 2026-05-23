package com.qiyoule.common.domain.message.query;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 短信参数
 * @author huwei
 * @date 2023/9/23 21:12
 */
@Data
@Accessors(chain = true)
public class SmsSendMessageQuery {
    /**
     * 目标手机
     */
    private List<String> phones;

    /**
     * 消息
     */
    private String message;
}
