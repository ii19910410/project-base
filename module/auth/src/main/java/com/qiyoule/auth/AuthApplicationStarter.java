package com.qiyoule.auth;

import com.qiyoule.common.core.constants.SystemConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;


/**
 * 消息服务启动类
 * @author huwei
 * @date 2023/9/15 20:46
 */
@Slf4j
@EnableDiscoveryClient
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class ,scanBasePackages = SystemConstants.PROJECT_BASE_PACKAGE)
public class AuthApplicationStarter {

    public static void main(String[] args) {
        log.info("【{}】启动中", AuthApplicationStarter.class.getName());
        SpringApplication.run(AuthApplicationStarter.class, args);
        log.info("【{}】启动成功...", AuthApplicationStarter.class.getName());
    }
}
