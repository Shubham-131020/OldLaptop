package com.example.service;

//import com.example.dao.Iproduct;
import com.example.dto.Customer;
//import com.example.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {
   /* @Autowired
    private Iproduct iproduct;
*/
   /* @KafkaListener(topics = "custom", groupId ="my-consumer-group1")
    public void listen(String message) {
      // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + message);
       // System.out.println(pro);

    }*/

    @KafkaListener(topics = "custom1", groupId ="Group1")
    public void listenCustoer(@Payload Customer customer) {
        // Product pro= iproduct.findByProdName(message);
        System.out.println("Consumed: " + customer);
        // System.out.println(pro);

    }

}
