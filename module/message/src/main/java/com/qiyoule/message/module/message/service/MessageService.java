package com.qiyoule.message.module.message.service;

import com.github.pagehelper.PageInfo;
import com.qiyoule.message.module.message.domain.entity.Message;
import com.baomidou.mybatisplus.extension.service.IService;
import com.qiyoule.message.module.message.domain.query.MessageQuery;

import java.util.Arrays;
import java.util.List;

/**
* com.qiyoule.message.module.message.domain.entity.Message模型业务接口
* @author: auth
* @date: 2023-10-06
*/
public interface MessageService extends IService<Message> {

    /**
     * 添加数据
     * @param query
     */
    default void addOne(MessageQuery query){
        addBatch(Arrays.asList(query));
    }

    /**
     * 批量添加数据
     * @param queryList
     */
    void addBatch(List<MessageQuery> queryList);

    /**
     * 更新指定数据
     * @param uid
     * @param query
     */
    void updateByUid(String uid, MessageQuery query);

    /**
     * 删除数据
     * @param uid
     */
    void removeByUid(String uid);

    /**
     * 获取指定数据
     * @param uid
     * @return
     */
    Message getOneByUid(String uid);

    /**
     * 获取指定用户的数据的总数
     * @param query
     * @return
     */
    int getCount(MessageQuery query);

    /**
     * 分页获取数据
     * @param query
     * @return
     */
    PageInfo<Message> getPage(MessageQuery query);
}