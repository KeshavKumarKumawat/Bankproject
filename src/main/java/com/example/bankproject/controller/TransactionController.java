package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.TransactionRequestDto;
import com.example.bankproject.dto.TransactionResponseDto;
import com.example.bankproject.myenum.TransactionType;
import com.example.bankproject.response.ApiResponse;
import com.example.bankproject.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/b1/transaction")
@Tag(name = "Transaction API" ,description = "Add")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

//    @PostMapping("/add")
//    public TransactionResponseDto add(@RequestBody TransactionRequestDto transactionRequestDto){
//        return transactionService.addAll(transactionRequestDto);
//    }

    @Operation(
            summary = "Deposit a money",
            description = "Customer is to deposit a money"
    )

    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Deposit successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "deposit amount exceeds a limit"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error"),
    })

    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse<String>> deposit(@RequestBody TransactionRequestDto transactionRequestDto) {
        String transactionResponse = transactionService.depositTransaction(transactionRequestDto);
        ApiResponse<String> response=new ApiResponse<>(200,"deposit successfully",transactionResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Withdraw a money",
            description = "Customer is to withdraw a money"
    )

    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "withdraw successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "withdraw amount exceeds a limit"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error"),
    })

    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse<String>> withdraw(@RequestBody TransactionRequestDto transactionRequestDto) {
        String transactionResponse = transactionService.withdrawTransaction(transactionRequestDto);
        ApiResponse<String> response=new ApiResponse<>(201,"withdraw successfully",transactionResponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

}
