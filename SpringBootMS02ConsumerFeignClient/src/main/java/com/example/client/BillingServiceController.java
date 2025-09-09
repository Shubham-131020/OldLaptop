package com.example.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("shopping/api")
public class BillingServiceController {
    @GetMapping("/details")
    @CircuitBreaker(name = "displayCircuit")//fallbackMethod = "displayShoppingDetailsFallback")
//@Retry(name = "displayCircuit")
    public String displayShoppingDetails()
    {
        String billDetails = serviceController.fetchBillDetails();
        return billDetails;
    }

    /*public String displayShoppingDetailsFallback(Throwable throwable)
    {
        System.out.println("aiuastdyas--------------------------------------------");
        return "Service is down please try after some time";
    }*/

@Autowired
public IBillingServiceController serviceController;
}
