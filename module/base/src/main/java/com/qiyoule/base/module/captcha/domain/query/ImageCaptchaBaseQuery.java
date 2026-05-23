package com.qiyoule.base.module.captcha.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 图片验证码基础查询类
 * @author huwei
 * @date 2023/9/19 13:24
 */
@ApiModel(value = "基础查询信息")
@Data
@Accessors(chain = true)
public class ImageCaptchaBaseQuery {

    /**
     * 宽度
     */
    @ApiModelProperty(value = "宽度")
    private Integer width;

    /**
     * 高度
     */
    @ApiModelProperty(value = "高度")
    private Integer height;

}
