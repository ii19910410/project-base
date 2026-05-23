package com.qiyoule.common.domain.message.query;

import lombok.Data;
import lombok.experimental.Accessors;


/**
 * 邮件查询类
 * @author huwei
 * @date 2023/9/27 10:43
 */
@Data
@Accessors(chain = true)
public class MailQuery {
    /**
     * 邮件地址
     */
    private String mail;
    /**
     * 标题
     */
    private String title;

    /**
     * 内容
     */
    private String content;
}
