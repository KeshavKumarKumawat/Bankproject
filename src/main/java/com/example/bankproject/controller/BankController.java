package com.example.bankproject.controller;

import com.example.bankproject.dto.BankRequestDto;
import com.example.bankproject.dto.BankResponseDto;
import com.example.bankproject.entity.Bank;
import com.example.bankproject.response.ApiResponse;
import com.example.bankproject.service.BankService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/b1/bank")
@Tag(name = "Bank API" ,description = "Add")
public class BankController {

    @Autowired
    private BankService bankservice;



    @PostMapping("/addBank")
    public ResponseEntity<ApiResponse<BankResponseDto>> add(@RequestBody @Valid BankRequestDto bankRequest){
       BankResponseDto BankResponse=bankservice.addAll(bankRequest);
       ApiResponse<BankResponseDto> response=new ApiResponse<>(200,"Bank Response Created Successfully",BankResponse);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }






//    @PostMapping("/add")
//    public Bank addAll(@RequestBody Bank bank){
//        return bankservice.addAll(bank);
//    }

}
