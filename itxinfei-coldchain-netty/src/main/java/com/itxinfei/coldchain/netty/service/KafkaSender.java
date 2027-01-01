package com.itxinfei.coldchain.netty.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * @author itxinfei（心飞为你飞）
 */
@Component
public class KafkaSender 
{
    private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(KafkaSender.class);
    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public boolean send(String topic, String message) {
        try {
            kafkaTemplate.send(topic, message);
        } catch (Exception e) {
            log.error("发送Kafka消息失败", e);
            return false;
        }
        return true;
    }
}
