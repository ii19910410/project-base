package com.qiyoule.auth.domain.query;

import lombok.Data;
import lombok.experimental.Accessors;

/**
 *
 * @author huwei
 * @date 2024/2/20 16:37
 */
@Data
@Accessors(chain = true)
public class DataRelationQuery{

    private String type;

    private String hostId;

    private String relationId;
}
