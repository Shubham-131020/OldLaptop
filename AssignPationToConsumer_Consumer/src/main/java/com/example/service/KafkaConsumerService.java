package com.example.service;

//import com.example.dao.Iproduct;

//import com.example.dto.Customer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {
   /* @Autowired
    private Iproduct iproduct;
*/
    @KafkaListener(topicPartitions = @TopicPartition(topic = "Assign", partitions = {"0"}),
            groupId = "my-consumer-group4")
    public void listen(String message) {
        //log.info();
      // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + message);
       // System.out.println(pro);

    }

    /*@KafkaListener(topics = "custom1", groupId ="Group1")
    public void listenCustoer(@Payload Customer customer) {
        // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + customer);
        // System.out.println(pro);

    }*/

}
