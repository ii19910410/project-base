package com.qiyoule.base;

import com.qiyoule.common.core.constants.SystemConstants;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;


/**
 * 
 * @author huwei
 * @date 2023/8/8 21:34
 */
@Slf4j
@EnableAspectJAutoProxy(proxyTargetClass = true ,exposeProxy = true)
@EnableFeignClients(basePackages = SystemConstants.PROJECT_BASE_PACKAGE)
@EnableDiscoveryClient
@SpringBootApplication(exclude = DataSourceAutoConfiguration.class ,scanBasePackages = SystemConstants.PROJECT_BASE_PACKAGE)
public class BaseApplication {

    public static void main(String[] args) {
        log.info("【{}】启动中",BaseApplication.class.getName());
        SpringApplication.run(BaseApplication.class, args);
        log.info("【{}】启动成功...",BaseApplication.class.getName());
    }
}
