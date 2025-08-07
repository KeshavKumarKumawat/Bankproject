package com.example.bankproject.controller;

import com.example.bankproject.dto.TransactionRequestDto;
import com.example.bankproject.dto.TransactionResponseDto;
import com.example.bankproject.myenum.TransactionType;
import com.example.bankproject.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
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
    public String add(@RequestParam float amount, @RequestParam TransactionType transactionType){
     return transactionService.deposit(amount,transactionType);
  }
}
