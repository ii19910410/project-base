package com.qiyoule.common.security.handler;

import com.qiyoule.common.security.domain.ClientInfo;

/**
 * 证书秘钥处理类
 * @author huwei
 * @date 2024/2/27 17:07
 */
public interface CertificateSecretHandler {

    String getSecret(ClientInfo clientInfo);
}
