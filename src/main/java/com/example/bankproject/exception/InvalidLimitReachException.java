package com.example.bankproject.exception;

public class InvalidLimitReachException extends RuntimeException{
    public InvalidLimitReachException(String message){
        super(message);
    }

}
