package com.example.bankproject.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class CustomerRequestDto {

//  @NotNull
    @NotEmpty  // Field must not be null and not empty.
    @Size(min = 3,max = 10) // Validates the size or length of strings, collections, arrays, or maps.
    private  String name;
//    @NotNull //  Field must not be null.
   @Pattern(regexp = "\\d{10}")   // Field must match the given regular expression.
    private String phone;

    @Email(message = "write valid email")
    private  String email;
    @NotBlank // Field must not be null, not empty, and not only whitespace.
    private  String address;
    private String role;

    @CreationTimestamp
    private LocalDateTime created_at;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getCreated_at() {
        return created_at;
    }

    public void setCreated_at(LocalDateTime created_at) {
        this.created_at = created_at;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
