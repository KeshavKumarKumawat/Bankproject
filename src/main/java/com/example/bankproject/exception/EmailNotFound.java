package com.example.bankproject.exception;

public class EmailNotFound extends RuntimeException{
    public EmailNotFound(String message){
        super (message);
    }
}
