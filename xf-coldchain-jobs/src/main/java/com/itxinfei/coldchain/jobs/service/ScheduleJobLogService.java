package com.itxinfei.coldchain.jobs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itxinfei.coldchain.common.job.entity.ScheduleJobLogEntity;
import com.itxinfei.coldchain.common.utils.PageUtils;

import java.util.Map;

/**
 * 定时任务日志
 */
public interface ScheduleJobLogService extends IService<ScheduleJobLogEntity> {
    PageUtils queryPage(Map<String, Object> params);
}
