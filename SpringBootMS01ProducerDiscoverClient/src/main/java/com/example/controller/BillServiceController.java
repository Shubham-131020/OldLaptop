package com.example.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billing")
public class BillServiceController {
    @GetMapping("/info")
    public String getBillingInfo()
    {
        return "We accdept Card Payment, UOI Payment,NetBanking Payment, COD";
    }
}
