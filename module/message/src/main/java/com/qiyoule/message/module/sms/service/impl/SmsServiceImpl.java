package com.qiyoule.message.module.sms.service.impl;

import cn.hutool.json.JSONUtil;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.qiyoule.message.module.sms.service.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.dromara.sms4j.api.entity.SmsResponse;
import org.dromara.sms4j.core.factory.SmsFactory;
import org.dromara.sms4j.provider.enumerate.SupplierType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * <p>短信接口实现类</p>
 *
 * @author huwei
 * @date 2023/9/23 9:36
 */
@Slf4j
@Service
@RefreshScope
public class SmsServiceImpl implements SmsService {

    /**
     * 阿里云短信
     */
    private static final String ALIBABA = "ALIBABA";
    /**
     * 华为云短信
     */
    private static final String HUAWEI = "HUAWEI";
    /**
     * 云片短信
     */
    private static final String YUNPIAN = "YUNPIAN";
    /**
     * 腾讯云短信
     */
    private static final String TENCENT = "TENCENT";
    /**
     * 合一短信
     */
    private static final String UNI_SMS = "UNI_SMS";
    /**
     * 京东云短信
     */
    private static final String JD_CLOUD = "JD_CLOUD";
    /**
     * 容联云短信
     */
    private static final String CLOOPEN = "CLOOPEN";
    /**
     * 亿美软通
     */
    private static final String EMAY = "EMAY";
    /**
     * 天翼云短信
     */
    private static final String CTYUN = "CTYUN";
    /**
     * 网易云短信
     */
    private static final String NETEASE = "NETEASE";

    /**
     * 短信类型持有容器
     */
    private static final Map<String ,SupplierType> SUPPLIER_TYPE_MAP = new HashMap<>(10);
    static {
        SUPPLIER_TYPE_MAP.put(ALIBABA ,SupplierType.ALIBABA);
        SUPPLIER_TYPE_MAP.put(HUAWEI ,SupplierType.HUAWEI);
        SUPPLIER_TYPE_MAP.put(YUNPIAN ,SupplierType.YUNPIAN);
        SUPPLIER_TYPE_MAP.put(TENCENT ,SupplierType.TENCENT);
        SUPPLIER_TYPE_MAP.put(UNI_SMS ,SupplierType.UNI_SMS);
        SUPPLIER_TYPE_MAP.put(JD_CLOUD ,SupplierType.JD_CLOUD);
        SUPPLIER_TYPE_MAP.put(CLOOPEN ,SupplierType.CLOOPEN);
        SUPPLIER_TYPE_MAP.put(EMAY ,SupplierType.EMAY);
        SUPPLIER_TYPE_MAP.put(CTYUN ,SupplierType.CTYUN);
        SUPPLIER_TYPE_MAP.put(NETEASE ,SupplierType.NETEASE);
    }

    /**
     * 短信类型，参见SupplierType枚举名称
     */
    @Value("${sms.enableName:EMAY}")
    private String enableName;

    @Override
    public void refreshConfig() {
        SmsFactory.refresh();
        log.info("[短信]最新配置信息已刷新");
    }

    @Override
    public void sendMessage(List<String> phoneList, String message) {
        SupplierType supplierType = checkAndGetSupplierType();
        phoneList.forEach(phone -> {
            SmsResponse smsResponse = SmsFactory.createSmsBlend(supplierType).sendMessage(phone, message);
            System.out.println(smsResponse.toString());
            System.out.println(JSONUtil.toJsonStr(smsResponse));

        });
    }

    @Override
    public void sendMessageAsync(List<String> phoneList, String message) {
        SupplierType supplierType = checkAndGetSupplierType();
        phoneList.forEach(phone -> {
            SmsFactory.createSmsBlend(supplierType).sendMessageAsync(phone, message);
        });
    }
    private SupplierType checkAndGetSupplierType() {
        SupplierType supplierType = adaptAndGetSupplierType();
        AssertUtil.isNotNull(supplierType, ServiceRuntimeException.instance(ApiCodeHelper.SERVER.B0001().getCode(), "未配置短信发送厂商"));
        return supplierType;
    }

    private SupplierType adaptAndGetSupplierType() {
        return SUPPLIER_TYPE_MAP.get(enableName);
    }
}
