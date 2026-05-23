package com.qiyoule.plugs.cache;

import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.core.RedisTemplate;

/**
 * 缓存监听器
 * @author huwei
 * @date 2022/11/27 13:28
 */
public class RedisCacheMessageListener implements MessageListener {

    private RedisTemplate<String, Object> redisTemplate;

    private AdaptCacheManager multiCacheManager;

    public RedisCacheMessageListener(RedisTemplate<String, Object> redisTemplate , AdaptCacheManager multiCacheManager) {
        super();
        this.redisTemplate = redisTemplate;
        this.multiCacheManager = multiCacheManager;
    }


    @Override
    public void onMessage(Message message, byte[] pattern) {
        //处理收到的消息，去清除其他多级缓存的一级缓存
        CacheMessage cacheMessage = (CacheMessage) redisTemplate.getValueSerializer().deserialize(message.toString().getBytes());

        //清除本地缓存
        multiCacheManager.clearLocal(cacheMessage.getName(), cacheMessage.getKey(), cacheMessage.getUniqueKey());
    }
}
