package com.qiyoule.common.security.filter;

import com.qiyoule.common.security.domain.ClientContext;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 客户端上下文持有类
 *
 * @author huwei
 * @date 2023/9/17 10:39
 */
public class ClientContextHolder {

    private static final ThreadLocal<ClientContext> container = new InheritableThreadLocal<>();


    public static ClientContext getContext() {
        return container.get();
    }

    static void init(HttpServletRequest request , HttpServletResponse response){
        container.set(new ClientContext(request ,response));
    }

    static void clear() {
        container.remove();
    }
}