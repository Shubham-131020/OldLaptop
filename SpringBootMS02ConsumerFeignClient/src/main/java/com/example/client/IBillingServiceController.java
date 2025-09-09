package com.example.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
             name="SpringBootMS02producerFeignClient",fallback = BillingServiceFallback.class
)

public interface IBillingServiceController {
    @GetMapping("/billing/api/info")
    public String fetchBillDetails();
}
