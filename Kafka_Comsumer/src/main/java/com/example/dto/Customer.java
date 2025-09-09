package com.example.dto;
import lombok.Data;
import java.io.Serializable;
public class Customer implements Serializable {

    private Integer cId;
    private String CName;
    private String CAddress;

    public Customer(Integer cId, String CName, String CAddress) {
        this.cId = cId;
        this.CName = CName;
        this.CAddress = CAddress;
    }
    public Customer() {
    }
    public Integer getcId() {
        return cId;
    }
       public void setcId(Integer cId) {
        this.cId = cId;
    }
    public String getCName() {
        return CName;
    }
    public void setCName(String CName) {
        this.CName = CName;
    }
    public String getCAddress() {
        return CAddress;
    }
    public void setCAddress(String CAddress) {
        this.CAddress = CAddress;
    }
    @Override
    public String toString() {
        return "Customer{" +
                "cId=" + cId +
                ", CName='" + CName + '\'' +
                ", CAddress='" + CAddress + '\'' +
                '}';
    }
}