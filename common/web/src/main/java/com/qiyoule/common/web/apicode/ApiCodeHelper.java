package com.qiyoule.common.web.apicode;

import com.qiyoule.common.web.holder.Holder;

/**
 * 错误码帮助类
 * @author huwei
 * @date 2023/8/20 9:57
 */
public class ApiCodeHelper {

    private static ApiCodeI18nAdapter apiCodeI18nAdapter;

    /**
     * 服务错误码
     */
    public static final ApiCodeServer SERVER = new ApiCodeServer();

    /**
     * 用户错误码
     */
    public static final ApiCodeUser USER = new ApiCodeUser();

    /**
     * 第三方错误码
     */
    public static final ApiCodeThird THIRD = new ApiCodeThird();

    /**
     * 正常码
     * @return
     */
    public static final ApiCode OK = ApiCodeConstants.ok();


    static ApiCode i18n(String code ,String message){
        return adapter().i18n(code ,message);
    }

    /**
     * i18n适配器
     * @return
     */
    static ApiCodeI18nAdapter adapter(){
        if(apiCodeI18nAdapter == null) {
            apiCodeI18nAdapter = Holder.getApplicationContext().getBean(ApiCodeI18nAdapter.class);
        }
        return apiCodeI18nAdapter;
    }
}
