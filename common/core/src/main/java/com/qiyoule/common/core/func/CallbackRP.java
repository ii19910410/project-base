package com.qiyoule.common.core.func;

/**
 * 有参数回调
 * @author huwei
 * @date 2023/2/23 14:50
 */
@FunctionalInterface
public interface CallbackRP<R,P> {

    /**
     * 回调
     */
    R call(P p);
}
