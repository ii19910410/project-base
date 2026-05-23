package com.qiyoule.common.web.apicode;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 接口编码
 * @author huwei
 * @date 2022/7/5 17:01
 */
@Data
@Accessors(chain = true)
@AllArgsConstructor
public class ApiCode {
    private String code;
    private String message;
}
