package com.itxinfei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 系统管理
 */
@SpringBootApplication
@EnableDiscoveryClient
public class XinfeiAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(XinfeiAdminApplication.class, args);
    }
}
