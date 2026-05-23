package com.qiyoule.common.security.config;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.util.IdUtil;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.security.helper.LoginHelper;
import org.springframework.stereotype.Component;


/**
 * 游客配置
 * @author huwei
 * @date 2023/11/5 15:53
 */
@Component
public class VisitorConfig {

    public void resetIfNeed(){
        if(StpUtil.isLogin()){
            return;
        }
        ClientInfo clientInfo = new ClientInfo();
        clientInfo.setId(IdUtil.simpleUUID()).setNickname("游客").setVisitor(true);
        LoginHelper.login(clientInfo);
        //设置登录token
        SaHolder.getResponse().setHeader(SaManager.getConfig().getTokenName() ,StpUtil.getTokenValue());
    }
}
