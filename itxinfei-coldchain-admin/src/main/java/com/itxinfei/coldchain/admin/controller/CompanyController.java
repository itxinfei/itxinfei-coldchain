package com.itxinfei.coldchain.admin.controller;

import com.itxinfei.coldchain.admin.service.CompanyService;
import com.itxinfei.coldchain.common.admin.entity.CompanyEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;
import com.itxinfei.coldchain.common.utils.Result;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.Map;
import java.util.UUID;

/**
 * 企业信息表
 *
 * @author itxinfei（心飞为你飞）
 */
@RestController
@RequestMapping("admin/company")
public class CompanyController {

    @Resource
    private CompanyService companyService;

    /**
     * 列表
     */
    @RequestMapping("/list")
    public Result list(@RequestParam Map<String, Object> params) {
        PageUtils page = companyService.queryPage(params);
        return Result.ok(page.getPageMap());
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public Result info(@PathVariable("id") String id) {
        CompanyEntity company = companyService.getById(id);
        return Result.ok().put("company", company);
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public Result save(@RequestBody CompanyEntity company) {
        String uuid = UUID.randomUUID().toString();
        company.setId(uuid);

        companyService.save(company);

        return Result.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public Result update(@RequestBody CompanyEntity company) {
        companyService.updateById(company);

        return Result.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public Result delete(String id) {
        companyService.removeById(id);

        return Result.ok();
    }

}
