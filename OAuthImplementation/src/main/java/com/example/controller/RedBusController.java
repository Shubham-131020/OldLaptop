package com.example.controller;

import com.nimbusds.jose.proc.SecurityContext;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.security.Security;

@RestController
@RequestMapping("/redbus")
public class RedBusController {
    @GetMapping("/")
    public String showHome()
    {
        return "Hello welcome";
    }
    @GetMapping("/after")
    public String afterLoging()
    {
        return "loging success";
    }
    /*public Authentication showUserDetails(Principal principal)
    {
        System.out.println("loging details : -"+principal.getName());

        return  SecurityContextHolder.getContext().getAuthentication() ;
    }*/

   /* public Authentication showUserDetails(Principal principal) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        System.out.println("Logged-in user: " + principal.getName());
        System.out.println("Authentication details: " + authentication);

        return authentication;
    }*/

    @GetMapping("/user")
    public ResponseEntity<String> showUserDetails(Principal principal) {
        System.out.println("Logged-in user: " + principal.getName());
        return ResponseEntity.ok("Authenticated user: " + principal.getName());
    }



}
