package com.itxinfei.coldchain.druid.service;

import com.itxinfei.coldchain.common.utils.Result;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * @author itxinfei（心飞为你飞）
 */
public interface DruidService {
    /**
     * 查询Druid数据列表
     */
    Result queryDruidList(@RequestParam Map<String, Object> params);

    /**
     * 查询设备Druid温度湿度（最近10条）
     */
    Result queryDruidTumHum(@RequestParam Map<String, Object> params);
}
