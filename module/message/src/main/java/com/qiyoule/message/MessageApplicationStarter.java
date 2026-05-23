package com.qiyoule.message;

import com.qiyoule.common.core.constants.SystemConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;


/**
 * 消息服务启动类
 * @author huwei
 * @date 2023/9/15 20:46
 */
@Slf4j
@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class ,scanBasePackages = SystemConstants.PROJECT_BASE_PACKAGE)
public class MessageApplicationStarter {

    public static void main(String[] args) {
        log.info("【{}】启动中", MessageApplicationStarter.class.getName());
        SpringApplication.run(MessageApplicationStarter.class, args);
        log.info("【{}】启动成功...", MessageApplicationStarter.class.getName());
    }
}
