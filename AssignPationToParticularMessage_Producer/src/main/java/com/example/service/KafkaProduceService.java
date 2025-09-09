package com.example.service;

import com.example.config.KafkaProducerConfig;
import com.example.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProduceService {
   // private static final   String topic ="message-topic";
    @Autowired
    private KafkaTemplate<String,Object> template;

    private KafkaProducerConfig config;

   /* public void sendMessage(String message) {
      for (int i=1;i<1000;i++) {
            template.send(config.topic, message + " " + i);
            System.out.println("Sent: " + message);
        }
    }*/
    public void sendCustomer(Customer customer ,int partiton) {
            template.send(config.topic, partiton, customer.getcId().toString(), customer );
            System.out.println("Sent to partiton : " +partiton+ " " + customer.toString());
    }


}
