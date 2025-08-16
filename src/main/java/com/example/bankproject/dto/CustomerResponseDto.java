package com.example.bankproject.dto;

import com.example.bankproject.myenum.CustomerType;

public class CustomerResponseDto {

    private  String name;
    private String phone;
    private  String email;
    private  String address;
    private CustomerType role=CustomerType.CUSTOMER;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public CustomerType getRole() {
        return role;
    }

    public void setRole(CustomerType role) {
        this.role = role;
    }
}
