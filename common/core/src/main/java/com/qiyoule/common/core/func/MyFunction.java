package com.qiyoule.common.core.func;

import java.io.Serializable;
import java.util.function.Function;

/**
 *
 * @author huwei
 * @date 2022/9/9 16:06
 */
public interface MyFunction<T ,R> extends Function<T, R>, Serializable {
}
