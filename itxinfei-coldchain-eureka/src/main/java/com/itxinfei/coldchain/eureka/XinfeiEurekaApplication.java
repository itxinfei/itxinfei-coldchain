package com.itxinfei.coldchain.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * 服务注册中心（cold-eureka）
 * @author Administrator
 */
@SpringBootApplication
@EnableEurekaServer
public class XinfeiEurekaApplication {
    public static void main(String[] args) {
        SpringApplication.run(XinfeiEurekaApplication.class, args);
    }
}
