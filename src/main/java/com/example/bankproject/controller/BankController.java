package com.example.bankproject.controller;

import com.example.bankproject.dto.BankRequestDto;
import com.example.bankproject.dto.BankResponseDto;
import com.example.bankproject.entity.Bank;
import com.example.bankproject.service.BankService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private BankService bankservice;

    @PostMapping("/add")
    public ResponseEntity<BankResponseDto> add(@RequestBody @Valid BankRequestDto bankRequest){
       BankResponseDto response=bankservice.addAll(bankRequest);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }






//    @PostMapping("/add")
//    public Bank addAll(@RequestBody Bank bank){
//        return bankservice.addAll(bank);
//    }

}
