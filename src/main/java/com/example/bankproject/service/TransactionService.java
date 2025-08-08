package com.example.bankproject.service;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.TransactionRequestDto;
import com.example.bankproject.dto.TransactionResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Transaction;
import com.example.bankproject.exception.InvalidAmountException;
import com.example.bankproject.exception.InvalidLimitReachException;
import com.example.bankproject.myenum.TransactionType;
import com.example.bankproject.repository.AccountRepository;
import com.example.bankproject.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;
    private AccountRepository accountrepository;

//    public TransactionResponseDto addAll(TransactionRequestDto transactionRequestDto){
//        Transaction transaction=new Transaction();
//
//        transaction.setTransactionId(transactionRequestDto.getTransactionId());
//        transaction.setCreated_at(transactionRequestDto.getCreated_at());
//
//       Transaction transaction1=transactionRepository.save(transaction);
//
//       TransactionResponseDto t=new TransactionResponseDto();
//        t.setId(transaction1.getId());
//        t.setTransactionId(transaction1.getTransactionId());
//        t.setCreated_at(transaction1.getCreated_at());
//
//        return t;
//    }

    public String deposit(double amount,TransactionType transactionType){
        if(amount<=0){
            throw new InvalidAmountException("Amount must be greater than Zero");
        }
        long limit=10000;
        if(amount>limit){
            throw new InvalidLimitReachException("Transaction amount");
        }

            Account account = new Account();

        if(account.getBalance()<amount){
            throw new IllegalArgumentException("Transaction are invalid");
        }

        account.setBalance(account.getBalance()+amount);

        accountrepository.save(account);

        Transaction t=new Transaction();
        t.setAmount(amount);
        t.setTransactionType(TransactionType.DEPOSIT);

        transactionRepository.save(t);
        return "transaction success";
    }

    public AccountResponseDto withdraw(AccountRequestDto accountRequest){
        String accNo=accountRequest.getAccountNumber();
//        double amount1=accountRequest.getAmount();

//        if(accountRequest.getA<=0){
//            throw new InvalidAmountException("Amount must be greater than Zero");
//        }
    }

}
