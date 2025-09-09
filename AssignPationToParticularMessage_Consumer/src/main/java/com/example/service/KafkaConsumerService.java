package com.example.service;

//import com.example.dao.Iproduct;

//import com.example.dto.Customer;
import com.example.dto.Customer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {
   /* @Autowired
    private Iproduct iproduct;
*/
    /*@KafkaListener(topicPartitions = @TopicPartition(topic = "Assign"),
            groupId = "my-consumer-group4")
    public void listen(String message) {
        //log.info();
      // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + message);
       // System.out.println(pro);

    }*/

    @KafkaListener(topics = "Assign", groupId ="my-consumer-group4")
    public void listenCustomer(Customer customer) {
        // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + customer);
        // System.out.println(pro);

    }

}
