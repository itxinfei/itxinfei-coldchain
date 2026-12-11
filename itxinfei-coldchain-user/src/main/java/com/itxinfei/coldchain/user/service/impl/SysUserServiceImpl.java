package com.itxinfei.coldchain.user.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itxinfei.coldchain.common.user.dao.SysUserDao;
import com.itxinfei.coldchain.common.user.entity.SysUserEntity;
import com.itxinfei.coldchain.user.service.SysUserService;
import org.springframework.stereotype.Service;


/**
 * 系统用户
 *
 *
 */
@Service("sysUserService")
public class SysUserServiceImpl extends ServiceImpl<SysUserDao, SysUserEntity> implements SysUserService {

	@Override
	public SysUserEntity queryByUserName(String username) {
		return baseMapper.queryByUserName(username);
	}

}