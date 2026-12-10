package com.itxinfei.coldchain.monitor.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.netty.entity.MessageEntity;

import java.util.Map;

public interface MessageService extends IService<MessageEntity> {
    IPage queryMessageRealtime(Map<String, Object> parames);
}
