package com.example.client;

import org.springframework.stereotype.Component;

@Component
public class BillingServiceFallback implements
IBillingServiceController{

    @Override
    public String fetchBillDetails() {
        return " Producer is DOWN! Returning fallback response from Consumer.";
    }
}
