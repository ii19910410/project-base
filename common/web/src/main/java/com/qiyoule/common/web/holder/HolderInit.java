package com.qiyoule.common.web.holder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

/**
 * 
 * @author huwei
 * @date 2023/2/12 21:16
 */
@Component
public class HolderInit {

    public HolderInit(@Autowired ApplicationContext applicationContext){
        Holder.init(applicationContext);
    }
}
