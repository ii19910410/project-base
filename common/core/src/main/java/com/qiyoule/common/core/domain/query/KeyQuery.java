package com.qiyoule.common.core.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 
 * @author huwei 
 * @date 2023/8/14 14:12
 */
@Data
@Accessors(chain = true)
public class KeyQuery<T> {

    private T key;
}
