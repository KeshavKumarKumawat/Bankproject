package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    private AccountService accountservice;

    // dto mapping

    @PostMapping("/add")
    public ResponseEntity<AccountResponseDto> add(@RequestBody AccountRequestDto accountRequest){
       AccountResponseDto response=accountservice.addAll(accountRequest);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @GetMapping("/get/{id}")
    public Optional<Account> findById(@PathVariable int id){
        return accountservice.getOne(id);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
         accountservice.delete(id);
    }











//    @PostMapping("/add")
//    public Account addAll(@RequestBody Account account){
//        return accountservice.addAll(account);
//    }
//
//    @GetMapping("/get")
//    public List<Account> getAll(){
//        return accountservice.getAll();
//    }
//
//    @GetMapping("/getone/{id}")
//    public Optional<Account> getOne(@PathVariable int id){
//        return accountservice.getOne(id);
//    }
//
//    @DeleteMapping("/deleteone/{id}")
//    public void deleteOne(@PathVariable int id){
//         accountservice.deleteOne(id);
//    }
//
//    @DeleteMapping("/delete")
//    public void deleteAll(Account account){
//   accountservice.deleteAll(account);
//    }
//
//    @PutMapping("/update/{id}")
//    public Account updateOne(@RequestBody Account account,@PathVariable int id){
//        return accountservice.updateOne(account,id);
//    }
 }
