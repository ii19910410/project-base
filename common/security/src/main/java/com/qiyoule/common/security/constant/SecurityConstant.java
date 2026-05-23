package com.qiyoule.common.security.constant;

import java.util.concurrent.TimeUnit;

/**
 * 安全常量
 * @author huwei
 * @date 2023/11/4 16:15
 */
public class SecurityConstant {

    /**
     * 证书
     */
    public static final String CERTIFICATE_NAME = "certificate";

    /**
     * 证书过期时间
     */
    public static long CERTIFICATE_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(15);

}
