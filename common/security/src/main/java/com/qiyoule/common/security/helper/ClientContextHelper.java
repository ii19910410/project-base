package com.qiyoule.common.security.helper;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.extra.servlet.ServletUtil;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.security.constant.SecurityConstant;
import com.qiyoule.common.security.domain.ClientContext;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.security.filter.ClientContextHolder;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;


/**
 * 业务上下文帮助对象
 * @author huwei
 * @date 2022/7/15 15:54
 */
public class ClientContextHelper {

    /**
     * 获取当前业务上下文
     * @return
     */
    public static ClientContext getContext(){
        return ClientContextHolder.getContext();
    }

    /**
     * 获取上下文，并验证是否登录
     * @return
     */
    public static ClientContext getContextAndCheckLogin(){
        checkLogin();
        return getContext();
    }

    /**
     * 获取当前用户的token
     * @return
     */
    public static String getToken() {
        return StpUtil.getTokenValue();
    }

    /**
     * 是否登录
     * @return
     */
    public static boolean isLogin(){
        return StpUtil.isLogin();
    }

    /**
     * 校验是否登录
     */
    public static void checkLogin() {
        AssertUtil.isTrue(isLogin() , ServiceRuntimeException.instance(ApiCodeHelper.USER.A0003()));
    }

    /**
     * 校验登录并获取客户信息
     * @return
     */
    public static ClientInfo checkAndGetClientInfo(){
        checkLogin();
        return getClientInfo();
    }

    /**
     * 获取客户信息
     * @return
     */
    public static ClientInfo getClientInfo(){
        return LoginHelper.parseAndGetFormCurrentLogin();
    }

    /**
     * 获取客户端ip地址
     * @return
     */
    public static String getClientIp() {
        return ServletUtil.getClientIP(ClientContextHelper.getContext().getRequest());
    }

    /**
     * 获取客户的证书信息
     * @return
     */
    public static String getCertificate() {
        return getContext().getRequest().getHeader(SecurityConstant.CERTIFICATE_NAME);
    }

}
