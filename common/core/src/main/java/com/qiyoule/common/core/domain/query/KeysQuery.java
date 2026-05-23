package com.qiyoule.common.core.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 *
 * @author huwei
 * @date 2023/3/5 10:24
 */
@Data
@Accessors(chain = true)
public class KeysQuery<T> {

    private List<T> list;
}
