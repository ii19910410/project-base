package com.qiyoule.common.domain.message.query;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
* @author: auth
* @date: 2023-10-06
*/
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class MessageQuery {

    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;

    /**
     * 备注
     */
    private String notes;

    /**
     * 消息类型
     */
    private String type;

    /**
     * 动作
     */
    private String action;

    /**
     * 状态；1 创建；2 等待；3 处理中；4 挂起；5 已处理；6 已完结；7 退回；8 撤销；9 关闭；
     */
    private Integer status;

    /**
     * 接收人id
     */
    private String recipientId;

    /**
     * 接收人
     */
    private String recipient;

    /**
     * 发送人id
     */
    private String senderId;

    /**
     * 发送人
     */
    private String sender;
}
