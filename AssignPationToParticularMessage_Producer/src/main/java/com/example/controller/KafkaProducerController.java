package com.example.controller;

//import com.example.dto.Customer;

import com.example.dto.Customer;
import com.example.service.KafkaProduceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaProducerController {
    @Autowired
    private KafkaProduceService service;
    //@GetMapping("/apimmm")
   /* public void getByName(@RequestParam String name)
    {
        System.out.println(name);
        service.sendMessage(name);
    }
*/
    @GetMapping("/api/{partition}")
    public void sendCustom(@RequestBody Customer customer,@PathVariable int partition)
    {
        System.out.println(customer.toString());
        service.sendCustomer(customer,partition);
    }

}
