package com.example.client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Random;

@RestController
@RequestMapping("/shopping")
public class ShioppingServiceConsumerController {

    @Autowired
    private BillingServiceConsumer consumer;
@GetMapping("/details")
    public ResponseEntity<String> showBillDetails()
    {
        System.out.println("InsideConsumerController");
        String billInfo = consumer.getBillInfo();
        String Billinfo="BillInfo : ="+new Random().nextInt(100000);
        return new ResponseEntity<String>(Billinfo+"------"+billInfo, HttpStatus.OK);
    }
}
