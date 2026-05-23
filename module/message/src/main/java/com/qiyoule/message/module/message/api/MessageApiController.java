package com.qiyoule.message.module.message.api;

import com.qiyoule.common.core.domain.query.ListQuery;
import com.qiyoule.common.core.enums.StatusEventEnum;
import com.qiyoule.common.web.result.Result;
import com.qiyoule.message.module.message.domain.query.MessageQuery;
import com.qiyoule.message.module.message.service.MessageService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


/**
* 消息内部接口
*
* @author: auth
* @date: 2023-10-06
*/
@Api(tags="消息内部接口")
@RestController
@RequestMapping("/api/message")
public class MessageApiController {

    @Autowired
    private MessageService baseService;

    @ApiOperation(value = "新增数据")
    @PostMapping("/addOne")
    public Result addOne(@Validated @RequestBody MessageQuery query) {
        this.baseService.addOne(query);
        return Result.success();
    }

    @ApiOperation(value = "批量新增数据")
    @PostMapping("/addBatch")
    public Result addBatch(@Validated @RequestBody ListQuery<MessageQuery> query) {
        this.baseService.addBatch(query.getList());
        return Result.success();
    }

    @ApiOperation(value = "更新处理中")
    @PostMapping("/updateProcessing/{uid}")
    public Result updateProcessed(@PathVariable String uid){
        this.baseService.updateByUid(uid ,new MessageQuery().setStatus(StatusEventEnum.processing.getValue()));
        return Result.success();
    }

    @ApiOperation(value = "更新完成")
    @PostMapping("/updateProcessed/{uid}")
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
}
