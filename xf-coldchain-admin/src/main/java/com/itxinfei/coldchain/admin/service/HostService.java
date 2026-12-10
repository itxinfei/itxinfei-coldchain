package com.itxinfei.coldchain.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.admin.entity.HostEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;

import java.util.Map;

/**
 * 主机管理
 */
public interface HostService extends IService<HostEntity> {
    PageUtils queryPage(Map<String, Object> params);
}

