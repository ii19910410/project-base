package com.qiyoule.common.security.handler.impl;

import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.security.handler.CertificateSecretHandler;
import org.springframework.stereotype.Component;

/**
 * 默认实现
 * @author huwei
 * @date 2024/2/27 17:18
 */
@Component
public class CertificateSecretHandlerImpl implements CertificateSecretHandler {
    @Override
    public String getSecret(ClientInfo clientInfo) {
        return clientInfo.getDys();
    }
}
