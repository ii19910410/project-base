package com.qiyoule.common.core.func;

/**
 * 有参数回调
 * @author huwei
 * @date 2023/2/23 14:50
 */
@FunctionalInterface
public interface CallbackP<P> {

    /**
     * 回调
     */
    void call(P p);
}
