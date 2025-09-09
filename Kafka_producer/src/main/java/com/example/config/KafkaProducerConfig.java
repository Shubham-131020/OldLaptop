package com.example.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaProducerConfig {
    public static final   String topic ="custom1";
    @Bean
    public NewTopic createTopic()
    {
       return new NewTopic(topic,3,(short)1);
    }
}
