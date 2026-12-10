package com.itxinfei.coldchain.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.admin.entity.WarehouseEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;

import java.util.Map;

/**
 * 库房管理
 */
public interface WarehouseService extends IService<WarehouseEntity> {
    PageUtils queryPage(Map<String, Object> params);
}

