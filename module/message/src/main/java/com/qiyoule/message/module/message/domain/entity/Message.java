package com.qiyoule.message.module.message.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.experimental.Accessors;

/**
*
* @author: auth
* @date: 2023-10-06
*/
@Data
@Accessors(chain = true)
public class Message implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 唯一编码
     */
    private String uid;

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
     * 接收时间，接收人读取该数据的时间
     */
    private LocalDateTime receiptTime;

    /**
     * 发送人id
     */
    private String senderId;

    /**
     * 发送人
     */
    private String sender;

    /**
     * 发送时间，本条数据创建的时间
     */
    private LocalDateTime sendTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
