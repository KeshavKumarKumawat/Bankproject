package com.example.bankproject.service;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.exception.InvalidAmountException;
import com.example.bankproject.myenum.AccountType;
import com.example.bankproject.repository.AccountRepository;
import com.example.bankproject.repository.CustomerRepository;
import com.example.bankproject.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerrepository;

    public AccountResponseDto addAll(AccountRequestDto accountRequest) {

        Account account=new Account();
        int cusIdDto=accountRequest.getCustomerId(); //2

        Optional<Customer> customer1= customerrepository.findById(cusIdDto);

        if(customer1.isEmpty())
        {
            throw new RuntimeException("Customer invalid");
        }
        Customer customer=customer1.get();
        account.setCustomer(customer);
        account.setBalance(accountRequest.getBalance());
        account.setAccountType(AccountType.SAVING);
        Account addAccount=accountRepository.save(account);

        AccountResponseDto accountResponse=new AccountResponseDto();
        accountResponse.setBalance(addAccount.getBalance());
        accountResponse.setAccountType(addAccount.getAccountType());
        accountResponse.setAccountNumber(addAccount.getAccountNumber());
        accountResponse.setCreated_at(addAccount.getCreated_at());

        return accountResponse;

    }
    public Optional<Account> findById(int id) {

        return accountRepository.findById(id);
    }

    public AccountResponseDto update( AccountRequestDto accountRequest,int id) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));


        account.setBalance(accountRequest.getBalance());
        Account updated = accountRepository.save(account);
        AccountResponseDto response = new AccountResponseDto();
        response.setAccountNumber(updated.getAccountNumber());
        response.setBalance(updated.getBalance());
        response.setAccountType(updated.getAccountType());
        response.setCreated_at(updated.getCreated_at());

        return response;

    }
    public String delete(int id) {
        accountRepository.deleteById(id);
        return "data deleted";

    }

}

//public Account add(Account act)
//{
//    act.setAccountNum(UUID.randomUUID().toString().substring(10));
//    return acc.save(act);
//
//}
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

