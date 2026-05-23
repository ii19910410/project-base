package com.qiyoule.message.module.mail.service.impl;

import cn.hutool.core.thread.ThreadUtil;
import com.qiyoule.message.module.mail.domain.query.MailQuery;
import com.qiyoule.message.module.mail.properties.MailProperties;
import com.qiyoule.message.module.mail.service.MailService;
import lombok.extern.slf4j.Slf4j;
import org.dromara.email.api.MailClient;
import org.dromara.email.comm.config.MailSmtpConfig;
import org.dromara.email.core.factory.MailFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 邮箱服务类
 * @author huwei
 * @date 2023/9/26 16:45
 */
@Slf4j
@Service
public class MailServiceImpl implements MailService {

    private MailProperties mailProperties;

    public MailServiceImpl(@Autowired MailProperties mailProperties){
        this.mailProperties = mailProperties;
        initMailClient(this.mailProperties);
    }

    private void initMailClient(MailProperties properties){
        MailSmtpConfig config = MailSmtpConfig.builder()
                .smtpServer(properties.getSmtp())
                .port(properties.getPort())
                .username(properties.getUsername())
                .password(properties.getPassword())
                .fromAddress(properties.getFromAddress())
                .isSSL(properties.isSsl() + "")
                .isAuth(properties.isAuth() + "")
                .build();
        MailFactory.put(properties.getName(),config);
    }

    @Override
    public MailClient getMailClient() {
        return MailFactory.createMailClient(mailProperties.getName());
    }

    @Override
    public boolean send(MailQuery query) {
        try{
            getMailClient().sendMail(query.getMail(),query.getTitle(),query.getContent());
            return true;
        }catch (Exception e){
            log.warn("[邮件]发送失败,用户信息:{}" ,query);
        }
        return false;
    }

    @Override
    public void sendAsync(MailQuery query) {
        ThreadUtil.execAsync(()->send(query));
    }
}
