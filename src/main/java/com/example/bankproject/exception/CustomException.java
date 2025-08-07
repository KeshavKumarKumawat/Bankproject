package com.example.bankproject.exception;

public class CustomException {

//    if(amount<=0){
//        return new InvalidAmountException("Already exists");
//    }

    public static class InvalidAmountException extends RuntimeException {
        public InvalidAmountException(String message) {
            super(message);
        }
    }

}
