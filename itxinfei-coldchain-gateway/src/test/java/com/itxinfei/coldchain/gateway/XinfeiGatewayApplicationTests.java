package com.itxinfei.coldchain.gateway;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

/** 网关上下文冒烟测试（原 JUnit4 写法在 Boot 4 / JUnit5 下无法编译，2026-12-28 迁移）。 */
@Disabled("上下文冒烟测试：需中间件环境（MySQL/Nacos/Redis），不参与 CI 测试门禁；本地联调时移除本注解")
@ExtendWith(SpringExtension.class)
@SpringBootTest
public class XinfeiGatewayApplicationTests {

	@Test
	public void contextLoads() {
	}

}
