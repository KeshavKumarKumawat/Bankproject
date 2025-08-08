package com.example.bankproject.service;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.exception.InvalidAmountException;
import com.example.bankproject.myenum.AccountType;
import com.example.bankproject.repository.AccountRepository;
import com.example.bankproject.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountrepository;

    public AccountResponseDto addAll(AccountRequestDto accountRequest) {

        Account account = new Account();
        account.setAccountNumber(accountRequest.getAccountNumber());
        account.setAccountType(AccountType.SAVING);

        Account account1 = accountrepository.save(account);


        AccountResponseDto acc = new AccountResponseDto();
//        acc.setId(account1.getId());
        acc.setAccountNumber(account1.getAccountNumber());
        acc.setAccountType(account1.getAccountType());
        acc.setCreated_at(account1.getCreated_at());

        return acc;
    }



    public Optional<Account> getOne(int id){
    return accountrepository.findById(id);
    }

    public void delete(int id){
        accountrepository.deleteById(id);
    }
}











//    public Account addAll(Account account){
//        return accountrepository.save(account);
//    }
//
//    public List<Account> getAll(){
//        return accountrepository.findAll();
//    }
//
//    public Optional<Account> getOne(int id){
//        return accountrepository.findById(id);
//    }
//
//    public void deleteOne(int id){
//        accountrepository.deleteById(id);
//    }
//
//    public void deleteAll(Account account){
//         accountrepository.delete(account);
//    }
//
//    public Account updateOne(Account account,int id){
//        Account newaccount=accountrepository.findById(id).get();
//       if(newaccount!=null){
//           newaccount.setAccountNumber(account.getAccountNumber());
//           newaccount.setAccountType(account.getAccountType());
//           newaccount.setBank(account.getBank());
//           newaccount.setCustomer(account.getCustomer());
//       }
//       return null;
//    }

