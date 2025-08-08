package com.example.bankproject.service;

import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.BankRequestDto;
import com.example.bankproject.dto.BankResponseDto;
import com.example.bankproject.entity.Bank;
import com.example.bankproject.repository.BankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BankService {

    @Autowired
    private BankRepository bankrepository;

    public BankResponseDto addAll(BankRequestDto bankRequest) {

        Bank bank = new Bank();
        bank.setName(bankRequest.getName());
        bank.setLocation(bankRequest.getLocation());
        bank.setCode(bankRequest.getCode());

       Bank bank1=bankrepository.save(bank);

        BankResponseDto b1=new BankResponseDto();
//        b1.setId(bank1.getId());
        b1.setName(bank1.getName());
        b1.setLocation(bank1.getLocation());
        b1.setCode(bank1.getCode());
        b1.setCreated_at(bank1.getCreated_at());

        return b1;

    }
}




//    public Bank addAll(Bank bank){
////        return  bankrepository.save(bank);
//    bank.setCreated_at(LocalDateTime.now());
//    return bankrepository.save(bank);
//    }
