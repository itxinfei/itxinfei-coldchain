package com.itxinfei.coldchain.jobs.task;

import com.itxinfei.coldchain.jobs.utils.DeviceClientFactory;
import org.springframework.stereotype.Component;

@Component("deviceM201002001")
public class DeviceM201002001 implements ITask {
    @Override
    public void run(String params) {
        if( params == null ){
            params = "M201002001";
        }

        DeviceClientFactory.getInstance().sendDeviceMessage(params);
    }
}
