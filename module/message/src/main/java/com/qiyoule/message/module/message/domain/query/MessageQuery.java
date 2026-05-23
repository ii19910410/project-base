package com.qiyoule.message.module.message.domain.query;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.qiyoule.common.core.constants.SystemConstants;
import com.qiyoule.common.core.domain.query.PageQuery;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.EqualsAndHashCode;

/**
* @author: auth
* @date: 2023-10-06
*/
@Data
@Accessors(chain = true)
@EqualsAndHashCode(callSuper = false)
public class MessageQuery extends PageQuery {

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
     * 参见{@link com.qiyoule.common.core.enums.StatusEventEnum}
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


    /**
     * 更新时间
     */
    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime updateTimeStart;

    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime updateTimeEnd;

    /**
     * 接收时间
     */
    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime sendTimeStart;

    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime sendTimeEnd;

    /**
     * 接收时间
     */
    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime recipientTimeStart;

    @JsonFormat(pattern = SystemConstants.DATE_TIME_FORMAT, timezone = SystemConstants.DATE_TIME_TIMEZONE)
    private LocalDateTime recipientTimeEnd;

}
