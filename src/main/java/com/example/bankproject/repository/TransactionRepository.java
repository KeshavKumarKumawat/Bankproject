package com.example.bankproject.repository;

import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction,String> {
//    Optional<Account> findByAccountNumber(String accountNumber);


}
