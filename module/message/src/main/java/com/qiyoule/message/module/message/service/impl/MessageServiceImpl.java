package com.qiyoule.message.module.message.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qiyoule.common.core.enums.StatusEventEnum;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.qiyoule.message.module.message.domain.entity.Message;
import com.qiyoule.message.module.message.domain.query.MessageQuery;
import com.qiyoule.message.module.message.mapper.MessageMapper;
import com.qiyoule.message.module.message.service.MessageService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qiyoule.orm.mysql.helper.MybatisPlusHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author auth
 * @since 2023-10-06
 */
@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements MessageService {

    @Override
    public void addBatch(List<MessageQuery> queryList) {
        if(CollectionUtil.isEmpty(queryList)){
            ServiceRuntimeException.throw0(ApiCodeHelper.USER.A0400());
        }

        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        List<Message> list = new ArrayList<>();
        for(MessageQuery query : queryList){
            Message message = BeanUtil.copyProperties(query ,Message.class);
            message.setUid(IdUtil.simpleUUID()).setSendTime(LocalDateTime.now());
            message.setSender(clientInfo.getNickname()).setSenderId(clientInfo.getId().toString());
            if(message.getStatus() == null) {
                message.setStatus(StatusEventEnum.created.getValue());
            }
            list.add(message);
        }
        this.saveBatch(list);
    }

    @Override
    public void updateByUid(String uid, MessageQuery query) {
        this.update(BeanUtil.toBean(query ,Message.class) ,new LambdaQueryWrapper<Message>().eq(Message::getUid ,uid));
    }

    @Override
    public void removeByUid(String uid) {
        this.remove(new LambdaQueryWrapper<Message>().eq(Message::getUid ,uid));
    }

    @Override
    public Message getOneByUid(String uid) {
        return this.getOne(new LambdaQueryWrapper<Message>().eq(Message::getUid ,uid) );
    }

    @Override
    public int getCount(MessageQuery query) {
        return this.count(createBaseWrapper(query));
    }

    @Override
    public PageInfo<Message> getPage(MessageQuery query) {
        PageHelper.startPage(query.getPageNum(),query.getPageSize());
        List<Message> list = this.list(createBaseWrapper(query));
        return new PageInfo<>(list);
    }

    private Wrapper<Message> createBaseWrapper(MessageQuery query) {
        LambdaQueryWrapper<Message> lambdaQueryWrapper = MybatisPlusHelper
                .createAndAutomaticMatchingIgnore(Message.class ,query ,Message::getTitle ,Message::getContent ,Message::getRecipient ,Message::getSender)
                .likeRight(StrUtil.isNotBlank(query.getTitle()) ,Message::getTitle ,query.getTitle())
                .like(StrUtil.isNotBlank(query.getContent()) ,Message::getContent ,query.getContent())
                .like(StrUtil.isNotBlank(query.getRecipient()) ,Message::getRecipient ,query.getRecipient())
                .like(StrUtil.isNotBlank(query.getSender()) ,Message::getSender ,query.getSender())
                .ge(query.getUpdateTimeStart() != null ,Message::getUpdateTime ,query.getUpdateTimeStart())
                .le(query.getUpdateTimeEnd() != null ,Message::getUpdateTime ,query.getUpdateTimeEnd())
                .ge(query.getRecipientTimeStart() != null ,Message::getReceiptTime ,query.getRecipientTimeStart())
                .le(query.getRecipientTimeEnd() != null ,Message::getReceiptTime ,query.getRecipientTimeEnd())
                .ge(query.getSendTimeStart() != null ,Message::getSendTime ,query.getSendTimeStart())
                .le(query.getSendTimeEnd() != null ,Message::getSendTime ,query.getSendTimeEnd());
        return lambdaQueryWrapper;
    }
}
