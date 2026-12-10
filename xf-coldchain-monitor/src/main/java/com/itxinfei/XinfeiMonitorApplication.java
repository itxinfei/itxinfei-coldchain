package com.itxinfei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 设备监控
 */
@SpringBootApplication
@EnableDiscoveryClient
public class XinfeiMonitorApplication {
    public static void main(String[] args) {
        SpringApplication.run(XinfeiMonitorApplication.class, args);
    }
}
