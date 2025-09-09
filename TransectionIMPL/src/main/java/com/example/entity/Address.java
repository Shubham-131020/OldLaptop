package com.example.entity;

import jakarta.persistence.Embeddable;

@Embeddable
public class Address {
    private String hNo;
    private String streetName;
    private  String city;
    private Long pindCode;


}
