package com.itxinfei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 *
 */
@SpringBootApplication
@EnableDiscoveryClient
public class XinfeiDruidApplication {
    public static void main(String[] args) {
        SpringApplication.run(XinfeiDruidApplication.class, args);
    }
}
