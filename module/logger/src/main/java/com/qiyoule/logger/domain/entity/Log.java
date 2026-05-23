package com.qiyoule.logger.domain.entity;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 日志
 * @author huwei
 * @date 2023/11/2 15:00
 */
@Data
@Accessors(chain = true)
public class Log implements Serializable {
    /**
     * 	日志来源：日志来源于哪个系统，哪个模块，哪个功能
     * 	日志类型：新增/删除/更新/查询/登录/其他
     * 	日志说明，
     * 	日志内容，
     * 	日志时间，
     * 	筛选条件数据，用于限制数据可见性
     * 	创建人名称：标记日志的生产者
     * 	创建人编码：创建人标识用于定位日志创建人
     * 	落盘时间：标记日志从生产到创建的处理时间
     */
    /**
     * 来源
     */
    private String source;

    /**
     * 类型
     */
    private String type;

    /**
     * 说明
     */
    private String notes;
    /**
     * 内容
     */
    private Object content;

    /**
     * 内容产生的时间戳
     */
    private Long createTimestamp;

    /**
     * 关联数据
     */
    private Object  relationData;

    /**
     * 创建人
     */
    private String creatorName;

    /**
     * 创建人编码
     */
    private String creatorId;

    /**
     * 记录时间
     */
    private LocalDateTime recordTime;

}
