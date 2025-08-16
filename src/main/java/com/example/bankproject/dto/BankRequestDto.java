package com.example.bankproject.dto;

import jakarta.validation.constraints.NotBlank;

public class BankRequestDto {

    @NotBlank(message = "Please provide a username")
    private String name;
    private String location;
    private String code;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
