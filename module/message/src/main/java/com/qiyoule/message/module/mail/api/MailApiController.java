package com.qiyoule.message.module.mail.api;

import com.qiyoule.common.web.result.Result;
import com.qiyoule.message.module.mail.domain.query.MailQuery;
import com.qiyoule.message.module.mail.service.MailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 邮件内部接口
 * @author huwei
 * @date 2023/9/27 10:40
 */
@Api(tags = "邮箱内部接口")
@RestController
@RequestMapping(value = "/api/mail")
public class MailApiController {

    @Autowired
    private MailService mailService;

    @ApiOperation("发送信息")
    @PostMapping("/sendAsync")
    public Result send(@Validated @RequestBody MailQuery query){
        this.mailService.sendAsync(query);
        return Result.success();
    }
}
