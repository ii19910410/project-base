package com.qiyoule.message.module.message.controller.auth;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.qiyoule.common.core.enums.StatusEventEnum;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.orm.mysql.helper.PageEnhanceHelper;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.message.module.message.service.MessageService;
import com.qiyoule.message.module.message.domain.entity.Message;
import com.qiyoule.message.module.message.domain.query.MessageQuery;
import com.qiyoule.message.module.message.domain.vo.MessageVo;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
* 消息管理接口
*
* @author: auth
* @date: 2023-10-06
*/
@Api(tags="消息接口")
@RestController
@RequestMapping("/auth/message")
public class MessageAuthController {

    @Autowired
    private MessageService baseService;

    @ApiOperation(value = "新增数据")
    @PostMapping("/addOne")
    public Result addOne(@Validated @RequestBody MessageQuery query) {
        this.baseService.addOne(query);
        return Result.success();
    }

    @ApiOperation(value = "更新处理中")
    @PostMapping("/updateProcessed/{uid}")
    public Result updateProcessed(@PathVariable String uid){
        this.baseService.updateByUid(uid ,new MessageQuery().setStatus(StatusEventEnum.processing.getValue()));
        return Result.success();
    }

    @ApiOperation(value = "更新完成")
    @PostMapping("/updateComplete/{uid}")
    public Result updateComplete(@PathVariable String uid){
        this.baseService.updateByUid(uid ,new MessageQuery().setStatus(StatusEventEnum.processed.getValue()));
        return Result.success();
    }

    @ApiOperation(value = "删除数据")
    @PostMapping("/remove/{uid}")
    public Result removeByUid(@PathVariable String uid){
        this.baseService.removeByUid(uid);
        return Result.success();
    }


    @ApiOperation(value = "查询数据")
    @PostMapping("/query/{uid}")
    public Result<MessageVo> queryByUid(@PathVariable String uid){
        Message message = this.baseService.getOneByUid(uid);
        MessageVo messageVo = BeanUtil.toBean(message, MessageVo.class);
        return Result.success(messageVo);
    }


    @ApiOperation(value = "查询指定用户的数据总数")
    @PostMapping("/queryCount")
    public Result<MessageVo> queryCount(String recipientId){
        MessageQuery query = new MessageQuery();
        recipientId = StrUtil.isBlank(recipientId) ? ClientContextHelper.getClientInfo().getId().toString() : recipientId;
        query.setRecipientId(recipientId);
        int count = this.baseService.getCount(query);
        return Result.success(count);
    }

    @ApiOperation(value = "查询指定用户的未处理数据总数")
    @PostMapping("/queryNotProcessCount")
    public Result<MessageVo> queryNotProcessCount(String recipientId){
        MessageQuery query = new MessageQuery().setStatus(StatusEventEnum.created.getValue());
        recipientId = StrUtil.isBlank(recipientId) ? ClientContextHelper.getClientInfo().getId().toString() : recipientId;
        query.setRecipientId(recipientId);
        int count = this.baseService.getCount(query);
        return Result.success(count);
    }

    @ApiOperation(value = "查询指定用户的处理中数据总数")
    @PostMapping("/queryProcessingCount")
    public Result<MessageVo> queryProcessingCount(String recipientId){
        MessageQuery query = new MessageQuery().setStatus(StatusEventEnum.processing.getValue());
        recipientId = StrUtil.isBlank(recipientId) ? ClientContextHelper.getClientInfo().getId().toString() : recipientId;
        query.setRecipientId(recipientId);
        int count = this.baseService.getCount(query);
        return Result.success(count);
    }

    @ApiOperation(value = "查询指定用户的已处理数据总数")
    @PostMapping("/queryProcessedCount")
    public Result<MessageVo> queryProcessedCount(String recipientId){
        MessageQuery query = new MessageQuery().setStatus(StatusEventEnum.processed.getValue());
        recipientId = StrUtil.isBlank(recipientId) ? ClientContextHelper.getClientInfo().getId().toString() : recipientId;
        query.setRecipientId(recipientId);
        int count = this.baseService.getCount(query);
        return Result.success(count);
    }

    @ApiOperation(value = "/分页查询")
    @PostMapping("/query/page")
    public Result<PageInfo<MessageVo>> queryPage(@Validated @RequestBody MessageQuery query) {
        String recipientId = StrUtil.isBlank(query.getRecipientId()) ? ClientContextHelper.getClientInfo().getId().toString() : query.getRecipientId();
        query.setRecipientId(recipientId);
        PageInfo<Message> pageInfo = this.baseService.getPage(query);
        PageInfo<MessageVo> result = PageEnhanceHelper.switchPageInfo(pageInfo ,MessageVo.class);
        return Result.success(result);
    }
}
