package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billing/api")
public class FeignBillingServiceController {
    @GetMapping("/info")
    public String getBillingInfo()
    {
        return "payaent accepted";
    }
}
