package com.example.bankproject.exception;

public class InvalidAccountNumberException extends RuntimeException{
    public InvalidAccountNumberException(String message){
        super(message);
    }
}
