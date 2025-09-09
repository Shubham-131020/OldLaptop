package com.example.dto;

import lombok.Data;

import java.io.Serializable;

public class Customer  implements Serializable {

    private static final long serialVersionUID = 1L; // You can set any unique long value

    private Integer cId;
    private String cName;
    private String cAddress;

    public Customer() {}

    public Customer(Integer cId, String cName, String cAddress) {
        this.cId = cId;
        this.cName = cName;
        this.cAddress = cAddress;
    }

    public Integer getcId() {
        return cId;
    }

    public void setcId(Integer cId) {
        this.cId = cId;
    }

    public String getcName() {
        return cName;
    }

    public void setcName(String cName) {
        this.cName = cName;
    }

    public String getcAddress() {
        return cAddress;
    }

    public void setcAddress(String cAddress) {
        this.cAddress = cAddress;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "cId=" + cId +
                ", cName='" + cName + '\'' +
                ", cAddress='" + cAddress + '\'' +
                '}';
    }
}
