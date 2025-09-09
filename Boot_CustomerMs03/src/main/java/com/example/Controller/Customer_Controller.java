package com.example.Controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-api")
@RefreshScope
public class Customer_Controller {

    @Value("${dbuser}")
    private String userNAme;
    @Value("${password}")
    private String password;
@GetMapping("/report")
    public ResponseEntity<String> getUserDatails()
    {
        String detail="Customer username = "+userNAme+ "password = "+password;
        return new ResponseEntity<String>(detail, HttpStatus.OK);
    }


}
