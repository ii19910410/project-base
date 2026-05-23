package com.qiyoule.feign.fallback;

import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.result.Result;
import org.springframework.stereotype.Component;

/**
 * 全局服务降级处理
 * @author huwei
 * @date 2023/12/29 16:21
 */
@Component
public class GlobalFeignFallback {

    public Result result(){
        return Result.fail(ApiCodeHelper.SERVER.B0001());
    }
}
