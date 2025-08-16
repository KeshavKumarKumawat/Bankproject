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
import org.springframework.mail.MailException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;
   @Autowired
   private AccountRepository accountrepository;

   @Autowired
   private  EmailService emailService;
    long limit=1000;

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

    public String depositTransaction(TransactionRequestDto transactionRequestDto){
        double amount=transactionRequestDto.getAmount();
        String accountNumber=transactionRequestDto.getAccountNumber();
        if(amount<=0){
            throw new InvalidAmountException("Insufficient amount");
        }
        if(amount >= limit){
            throw new InvalidLimitReachException("Transaction amount exceed by a limit");
        }

        Optional<Account> accountOptional=accountrepository.findByAccountNumber(accountNumber);


//        if(account.getBalance()<amount){
//            throw new IllegalArgumentException("Transaction are invalid");
//        }
//
//        account.setBalance(account.getBalance()+amount);
//
//        accountrepository.save(account);

        if(accountOptional.isEmpty()){
            throw new RuntimeException("Account number does not exist : "+accountNumber);
        }

        Account account=accountOptional.get(); // get a single row

        double databaseBalance=account.getBalance();
        databaseBalance=databaseBalance + amount;

        account.setBalance(databaseBalance);

        accountrepository.save(account);

        Transaction t=new Transaction();
        t.setAmount(amount);
        t.setTransactionType(TransactionType.DEPOSIT);
        t.setAccount(account);

        transactionRepository.save(t);
        emailService.sendVerificationEmail(account.getCustomer().getEmail(),accountNumber,amount,databaseBalance);
        return "transaction success";



    }

    public String withdrawTransaction(TransactionRequestDto transactionRequestDto) {
        String accNo = transactionRequestDto.getAccountNumber();
        double amount1 = transactionRequestDto.getAmount();

        if(amount1<=0){
            throw new InvalidAmountException("Insufficient amount");
        }

        if(amount1>limit){
            throw new InvalidLimitReachException("Transaction amount exceed by a limit");
        }

        Optional<Account> accountOptional=accountrepository.findByAccountNumber(accNo);

        Account account =accountOptional.get();
        double databaseBalance = account.getBalance();
        if(databaseBalance<amount1)
        {
            throw new InvalidAmountException("Invalid transaction type.");
        }
        databaseBalance=databaseBalance-amount1;
        account.setBalance(databaseBalance);
        accountrepository.save(account);


        Transaction t = new Transaction();
        t.setAmount(amount1);
        t.setAccount(account);
        t.setTransactionType(TransactionType.WITHDRAW);

        transactionRepository.save(t);
        emailService.sendVerificationEmail(account.getCustomer().getEmail(),accNo,amount1,databaseBalance);
        return "transaction success";
    }



}
