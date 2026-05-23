package com.qiyoule.message.module.mail.service;

import com.qiyoule.message.module.mail.domain.query.MailQuery;
import org.dromara.email.api.MailClient;

/**
 * 邮箱服务接口
 * @author huwei
 * @date 2023/9/26 16:45
 */
public interface MailService {

    /**
     * 获取邮件客户端
     * @return
     */
    MailClient getMailClient();
    /**
     * 发送邮件
     * @param query
     * @return
     */
    boolean send(MailQuery query);

    /**
     * 发送邮件异步
     * @param query
     */
    void sendAsync(MailQuery query);
}
