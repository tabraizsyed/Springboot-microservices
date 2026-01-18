package com.example.Employeeservice.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics="employee-bulk-topic", groupId = "employee-group")
    public void consume(String message){
        System.out.println("kafka message Received" + message);
    }
}
