package com.consumer_kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {
    @KafkaListener(topics = "test-topic", groupId = "my-group")
    public void consume(String message){
        System.out.println("📥 Received: "+message);
    }
}
