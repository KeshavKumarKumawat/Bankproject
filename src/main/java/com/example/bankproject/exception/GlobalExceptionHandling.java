package com.example.bankproject.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandling {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex) {
        String defaultMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0) // Get the first field error
                .getDefaultMessage();

        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("MyDefaultMethod", defaultMessage);

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

    @ExceptionHandler(InvalidAmountException.class)
    public ResponseEntity<String> invalidAmountGlobalHandlerMethod(InvalidAmountException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidAccountNumberException.class)
    public ResponseEntity<String> invalidAccountNumberGlobalHandlerMethod(InvalidAccountNumberException ex){
        return new ResponseEntity<>("Invalid account number",HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidLimitReachException.class)
    public ResponseEntity<String> invalidLimitReachGlobalHandlerMethod(InvalidLimitReachException ex){
        return new ResponseEntity<>("Your account limit has been reached",HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EmailNotFound.class)
    public ResponseEntity<String> emailNotFoundGlobalHandlerMethod(EmailNotFound ex){
        return new ResponseEntity<>("Invalid email",HttpStatus.BAD_REQUEST);
     }

     @ExceptionHandler(InvalidPasswordException.class)
    public ResponseEntity<String> invalidPasswordGlobalHandlerMethod(InvalidPasswordException ex){
            return new ResponseEntity<>("Invalid password",HttpStatus.BAD_REQUEST);
     }
    }

