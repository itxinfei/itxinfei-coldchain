package com.itxinfei.coldchain.monitor;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@Disabled("上下文冒烟测试：需中间件环境（MySQL/Nacos/Redis），不参与 CI 测试门禁；本地联调时移除本注解")
@ExtendWith(SpringExtension.class)
@SpringBootTest
public class XinfeiMonitorApplicationTests {

	@Test
	public void contextLoads() {
	}

}
