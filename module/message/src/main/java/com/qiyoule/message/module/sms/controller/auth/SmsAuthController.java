package com.qiyoule.message.module.sms.controller.auth;

import com.qiyoule.common.web.result.Result;
import com.qiyoule.message.module.sms.domain.query.SmsSendMessageQuery;
import com.qiyoule.message.module.sms.service.SmsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 短信管理接口
 * @author huwei
 * @date 2023/9/23 8:55
 */
@Api(tags="短信管理接口")
@RestController
@RequestMapping("/admin/sms")
public class SmsAuthController {

    @Autowired
    private SmsService smsService;

    /**
     * 发送短信消息
     * @param query
     * @return
     */
    @ApiOperation(value = "发送消息")
    @PostMapping("/sendMessage")
    public Result sendMessage(@Validated @RequestBody SmsSendMessageQuery query){
        this.smsService.sendMessage(query.getPhones().get(0) ,query.getMessage());
        return Result.success();
    }

    /**
     * 发送短信消息异步
     * @param query
     * @return
     */
    @ApiOperation(value = "发送消息异步")
    @PostMapping("/sendMessageAsync")
    public Result sendMessageAsync(@Validated @RequestBody SmsSendMessageQuery query){
        this.smsService.sendMessageAsync(query.getPhones().get(0) ,query.getMessage());
        return Result.success();
    }

    /**
     * 发送消息批量
     * @param query
     * @return
     */
    @ApiOperation(value = "发送消息批量")
    @PostMapping("/sendMessageBatch")
    public Result sendMessageBatch(@Validated @RequestBody SmsSendMessageQuery query){
        this.smsService.sendMessage(query.getPhones() ,query.getMessage());
        return Result.success();
    }

    /**
     * 发送消息批量、异步
     * @param query
     * @return
     */
    @ApiOperation(value = "发送消息批量、异步")
    @PostMapping("/sendMessageBatchAsync")
    public Result sendMessageBatchAsync(@Validated @RequestBody SmsSendMessageQuery query){
        this.smsService.sendMessageAsync(query.getPhones() ,query.getMessage());
        return Result.success();
    }
}
