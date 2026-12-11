package com.itxinfei.coldchain.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.user.entity.SysUserEntity;


/**
 * 系统用户
 */
public interface SysUserService extends IService<SysUserEntity> {
    /**
     * 根据用户名，查询系统用户
     */
    SysUserEntity queryByUserName(String username);
}
