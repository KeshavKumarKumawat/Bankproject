package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.TransactionRequestDto;
import com.example.bankproject.dto.TransactionResponseDto;
import com.example.bankproject.myenum.TransactionType;
import com.example.bankproject.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

//    @PostMapping("/add")
//    public TransactionResponseDto add(@RequestBody TransactionRequestDto transactionRequestDto){
//        return transactionService.addAll(transactionRequestDto);
//    }

  @PostMapping("/deposit")
    public ResponseEntity<String> add(@RequestParam float amount, @RequestParam TransactionType transactionType){
    String response=transactionService.deposit(amount,transactionType);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
  }

    @PostMapping("/withdraw")
    public ResponseEntity<AccountResponseDto> add(@RequestBody AccountRequestDto accountRequest){
        AccountResponseDto response=accountservice.withdraw(accountRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
