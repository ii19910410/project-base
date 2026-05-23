package com.qiyoule.message.module.sms.listener;

import com.alibaba.cloud.nacos.NacosConfigManager;
import com.alibaba.nacos.api.config.ConfigChangeEvent;
import com.alibaba.nacos.client.config.listener.impl.AbstractConfigChangeListener;
import com.qiyoule.message.module.sms.service.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * 短信配置文件刷新监听类
 * <p>监听nacos中refreshCount值的变化，当值改变时则通知短信服务类更新短信配置信息</p>
 * @author huwei
 * @date 2023/9/23 10:51
 */
@Slf4j
@Component
public class SmsConfigRefreshListener {

    /**
     * 短信刷新值
     */
    @Value(value = "${sms.refresh.count}")
    private int count;

    /**
     * 监听配置文件名称
     */
    @Value("${sms.refresh.configName:message-sms.yaml}")
    private String configName = "message-sms.yaml";

    /**
     * 监听配置文件分组
     */
    @Value("${sms.refresh.configGroup:qiyoule.v1}")
    private String configGroup = "qiyoule.v1";

    @Autowired
    private NacosConfigManager nacosConfigManager;

    @Autowired
    private SmsService smsService;

    @PostConstruct
    public void init() {
       listener();
    }

    private void listener(){
        try {
            nacosConfigManager.getConfigService().addListener(configName, configGroup, new SmsConfigChangeListener());
            log.info("[配置]短信配置刷新监听成功，配置文件：{} ,配置分组：{}" ,configName ,configGroup);
        }catch (Exception e) {
            log.warn("[配置]短信配置刷新监听失败，配置文件：{} ,配置分组：{}" ,configName ,configGroup,e);
        }
    }

    /**
     * 短信配置改变监听类
     * @author huwei
     * @date 2023/9/23 11:13
     */
    class SmsConfigChangeListener extends AbstractConfigChangeListener {

        /**
         * 短信刷新值配置路径
         */
        private static final String REFRESH_COUNT_PATH = "sms.refresh.count";

        @Override
        public void receiveConfigChange(ConfigChangeEvent configChangeEvent) {
            //配置更新
            if(configChangeEvent.getChangeItem(REFRESH_COUNT_PATH) != null){
                smsService.refreshConfig();
            }
        }
    }

}
