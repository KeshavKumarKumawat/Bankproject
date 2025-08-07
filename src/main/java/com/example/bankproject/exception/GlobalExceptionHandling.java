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
    public String invalidAmountGlobalHandlerMethod(InvalidAmountException ex){
        return "Invalid amount";
    }

    @ExceptionHandler(InvalidAccountNumberException.class)
    public String invalidAccountNumberGlobalHandlerMethod(InvalidAccountNumberException ex){
        return "Invalid account number";
    }

    @ExceptionHandler(InvalidLimitReachException.class)
    public String invalidLimitReachGlobalHandlerMethod(InvalidLimitReachException ex){
        return "Your account limit has been reached";
    }

    @ExceptionHandler(EmailNotFound.class)
    public String emailNotFoundGlobalHandlerMethod(EmailNotFound ex){
        return "Invalid email";
     }
    }

