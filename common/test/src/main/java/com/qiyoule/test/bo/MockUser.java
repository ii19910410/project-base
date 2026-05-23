package com.qiyoule.test.bo;

import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.security.helper.LoginHelper;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 模拟用户
 * @author huwei
 * @date 2024/2/27 10:06
 */
@Data
@Accessors(chain = true)
public class MockUser {

    private String token;

    public ClientInfo parseAndGet(){
        return LoginHelper.parseAndGet(token);
    }
}
