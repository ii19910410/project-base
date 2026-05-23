package com.qiyoule.message.module.mail.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;

/**
 * 邮件查询类
 * @author huwei
 * @date 2023/9/27 10:43
 */
@ApiModel
@Data
@Accessors(chain = true)
public class MailQuery {
    /**
     * 邮件地址
     */
    @ApiModelProperty("邮件地址")
    @Pattern(regexp = "[\\w!#$%&'*+/=?^_`{|}~-]+(?:\\.[\\w!#$%&'*+/=?^_`{|}~-]+)*@(?:[\\w](?:[\\w-]*[\\w])?\\.)+[\\w](?:[\\w-]*[\\w])?" ,message = "{MailQuery.mail.pattern}")
    @NotNull(message = "{MailQuery.mail}")
    private String mail;
    /**
     * 标题
     */
    @ApiModelProperty("标题")
    @NotNull(message = "{MailQuery.title}")
    private String title;

    /**
     * 内容
     */
    @ApiModelProperty("内容")
    @NotNull(message = "{MailQuery.content}")
    private String content;
}
