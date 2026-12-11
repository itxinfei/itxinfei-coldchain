package com.itxinfei.coldchain.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.admin.entity.MonitorEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;

import java.util.Map;

/**
 * 监控设置
 */
public interface MonitorService extends IService<MonitorEntity> {
    PageUtils queryPage(Map<String, Object> params);
}

