package com.itxinfei.coldchain.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.admin.entity.MeterEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;

import java.util.Map;

/**
 * 仪表管理
 */
public interface MeterService extends IService<MeterEntity> {
    PageUtils queryPage(Map<String, Object> params);
}

