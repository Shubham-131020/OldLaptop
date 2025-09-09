package com.example.service;

import com.example.config.KafkaProducerConfig;
import com.example.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.example.config.KafkaProducerConfig.topic;
import static org.springframework.kafka.support.KafkaHeaders.TOPIC;

@Service
public class KafkaProduceService {
   // private static final   String topic ="message-topic";
    @Autowired
    private KafkaTemplate<String,Object> template;

    private KafkaProducerConfig config;

    public void sendMessage(String message) {
//        for (int i=1;i<10000;i++) {
//            template.send(config.topic, message + " " + i);
//            System.out.println("Sent: " + message);
//        }
    }


    public void sendCustomer(Customer customer) {
            template.send(config.topic, customer );
            System.out.println("Sent: " + customer.toString());
    }


}
