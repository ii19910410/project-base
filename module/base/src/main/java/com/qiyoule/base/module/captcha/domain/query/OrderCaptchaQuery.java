package com.qiyoule.base.module.captcha.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import java.awt.Point;
import java.util.List;

/**
 * 顺序验证码查询类
 * @author huwei
 * @date 2023/9/16 10:51
 */
@ApiModel(value = "点位")
@Data
@Accessors(chain = true)
public class OrderCaptchaQuery {

    /**
     * 顺序点位
     */
    @NotNull(message = "{OrderCaptchaQuery.orders}")
    @ApiModelProperty(required = true ,value = "点位集")
    private List<Point> orders;
}
