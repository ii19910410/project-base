package com.qiyoule.message.module.sms.domain.query;

import com.qiyoule.common.web.valid.ArrayElement;
import com.qiyoule.common.web.valid.ValidA;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 短信参数
 * @author huwei
 * @date 2023/9/23 21:12
 */
@ApiModel("短信参数")
@Data
@Accessors(chain = true)
public class SmsSendMessageQuery {
    /**
     * 目标手机
     */
    @ApiModelProperty(name = "手机集" ,required = true)
    @ArrayElement(regexp = "^1[3456789]\\d{9}$",message = "{SmsSendMessageQuery.phones.ArrayElement}")
    @NotNull(message = "{SmsSendMessageQuery.phones}")
    private List<String> phones;

    /**
     * 消息
     */
    @ApiModelProperty(name = "消息" ,required = true)
    @NotNull(message = "{SmsSendMessageQuery.message}")
    private String message;
}
