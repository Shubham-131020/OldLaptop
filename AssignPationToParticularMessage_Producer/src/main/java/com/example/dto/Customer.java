package com.example.dto;
import java.io.Serializable;

public class Customer implements Serializable {

    private Integer cId;
    private String cName;
    private String cAddress;

    public Customer(Integer cId, String CName, String CAddress) {
        this.cId = cId;
        this.cName = CName;
        this.cAddress = CAddress;
    }
    public Customer() {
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
                ", CName='" + cName + '\'' +
                ", CAddress='" + cAddress + '\'' +
                '}';
    }
}