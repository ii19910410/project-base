package com.qiyoule.common.core.func;

/**
 * 有参数回调
 * @author huwei
 * @date 2023/2/23 14:50
 */
@FunctionalInterface
public interface CallbackR<R> {

    /**
     * 回调
     */
    R call();
}
