package com.itxinfei.coldchain.jobs.task;

import com.itxinfei.coldchain.jobs.utils.DeviceClientFactory;
import org.springframework.stereotype.Component;

@Component("deviceM101002001")
public class DeviceM101002001 implements ITask {
    @Override
    public void run(String params) {
        if( params == null ){
            params = "M101002001";
        }

        DeviceClientFactory.getInstance().sendDeviceMessage(params);
    }
}
