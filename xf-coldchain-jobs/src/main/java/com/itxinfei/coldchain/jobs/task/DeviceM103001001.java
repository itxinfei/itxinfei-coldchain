package com.itxinfei.coldchain.jobs.task;

import com.itxinfei.coldchain.jobs.utils.DeviceClientFactory;
import org.springframework.stereotype.Component;

@Component("deviceM103001001")
public class DeviceM103001001 implements ITask {
    @Override
    public void run(String params) {
        if( params == null ){
            params = "M103001001";
        }

        DeviceClientFactory.getInstance().sendDeviceMessage(params);
    }
}
