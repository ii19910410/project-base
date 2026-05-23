package com.qiyoule.plugs.cache.service;

/**
 * 数据生产接口
 * @author huwei
 * @date 2023/9/21 13:59
 */
@FunctionalInterface
public interface DataProducer<T> {
    /**
     * 数据生产方法
     * @return
     */
    T product();
}
