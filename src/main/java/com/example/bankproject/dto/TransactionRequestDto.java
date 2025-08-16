package com.example.bankproject.dto;

import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

public class TransactionRequestDto {

    private double amount;
    private String accountNumber;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}
