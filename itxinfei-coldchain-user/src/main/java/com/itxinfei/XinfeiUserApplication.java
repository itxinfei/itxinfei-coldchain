package com.itxinfei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * 用户服务
 */
@SpringBootApplication
@EnableDiscoveryClient
public class XinfeiUserApplication {
    public static void main(String[] args) {
        SpringApplication.run(XinfeiUserApplication.class, args);
    }
}
