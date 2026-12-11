package com.itxinfei.coldchain.jobs.task;

import com.itxinfei.coldchain.jobs.utils.DeviceClientFactory;
import org.springframework.stereotype.Component;

@Component("deviceM402002002")
public class DeviceM402002002 implements ITask {
    @Override
    public void run(String params) {
        if( params == null || params.isEmpty()){
            params = "M402002002";
        }

        DeviceClientFactory.getInstance().sendDeviceMessage(params);
    }
}
