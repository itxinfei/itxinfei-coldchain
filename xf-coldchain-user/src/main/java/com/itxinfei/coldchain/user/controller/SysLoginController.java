package com.itxinfei.coldchain.user.controller;

import com.itxinfei.coldchain.common.utils.Result;
import com.itxinfei.coldchain.common.user.entity.SysLoginForm;
import com.itxinfei.coldchain.common.user.entity.SysUserEntity;
import com.itxinfei.coldchain.user.service.SysUserService;
import com.itxinfei.coldchain.user.service.SysUserTokenService;
import org.apache.shiro.crypto.hash.Sha256Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录相关
 */
@RestController
@RequestMapping("sys/user")
public class SysLoginController {
    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysUserTokenService sysUserTokenService;

    /**
     * 登录
     */
    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody SysLoginForm form) throws IOException {
        //用户信息
        SysUserEntity user = sysUserService.queryByUserName(form.getUsername());
        //账号不存在、密码错误
        if (user == null || !user.getPassword().equals(new Sha256Hash(form.getPassword(), user.getSalt()).toHex())) {
            return Result.error("账号或密码不正确");
        }
        //生成token，并保存到数据库
        Result r = sysUserTokenService.createToken(user.getUserId());
        return r;
    }


    /**
     * 退出
     */
    @PostMapping("/logout")
    public Result logout(@RequestHeader(value = "token") String token) {
        sysUserTokenService.logout(token);
        return Result.ok();
    }

    /**
     * 用户信息
     */
    @GetMapping("/info")
    public Result userInfo() {
        SysUserEntity user = sysUserService.queryByUserName("admin");
        Map<String, Object> map = new HashMap<String, Object>();
        map.put("name", user.getUsername());
        map.put("company", "传智播客");
        map.put("phone", "");
        map.put("avatar", "");
        map.put("username", user.getUsername());
        map.put("logintime", "");
        return Result.ok(map);
    }
}
