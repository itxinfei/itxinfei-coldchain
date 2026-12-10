package com.itxinfei.coldchain.jobs.task;

import com.itxinfei.coldchain.jobs.utils.DeviceClientFactory;
import org.springframework.stereotype.Component;

@Component("deviceM402001001")
public class DeviceM402001001 implements ITask {
    @Override
    public void run(String params) {
        if( params == null || params.isEmpty()){
            params = "M402001001";
        }

        DeviceClientFactory.getInstance().sendDeviceMessage(params);
    }
}
