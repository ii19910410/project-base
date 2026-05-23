package com.qiyoule.common.web.apicode;

import cn.hutool.core.util.StrUtil;
import com.qiyoule.common.web.i18n.CustomMessageSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

/**
 * 错误码国际化适配类
 * @author huwei
 * @date 2023/8/20 10:02
 */
@Component
class ApiCodeI18nAdapter {

    @Autowired
    private CustomMessageSource messageSource;

    /**
     * 国际化处理
     * @param code
     * @param message
     * @return
     */
    ApiCode i18n(String code , String message){
        String target = this.messageSource.getMessageDefaultNull(code ,null , LocaleContextHolder.getLocale());
        String result = StrUtil.isBlank(target) ? message : target;
        return new ApiCode(code ,result);
    }

    /**
     * 国际化处理
     * @param apiCode
     * @return
     */
    ApiCode i18n(ApiCode apiCode){
        return i18n(apiCode.getCode() , apiCode.getMessage());
    }
}
