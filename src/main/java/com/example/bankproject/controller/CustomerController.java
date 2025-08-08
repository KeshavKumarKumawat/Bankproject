package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.CustomerRequestDto;
import com.example.bankproject.dto.CustomerResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Autowired
    private CustomerService customerservice;

    @PostMapping("/add")
    public ResponseEntity<CustomerResponseDto> add(@Valid @RequestBody CustomerRequestDto customerRequest){
        CustomerResponseDto response=customerservice.addAll(customerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/get/{id}")
    public Optional<Customer> findById(@PathVariable int id){
        return customerservice.getOne(id);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable int id){
        customerservice.delete(id);
    }


//    @PostMapping("/add")
//    public Customer add(@RequestBody Customer customer){
//        return customerservice.addAll(customer);
//    }

//    @GetMapping("/get")
//    public List<Customer> getAll(){
//  return customerservice.getAll();
//    }

//    @GetMapping("/getOne/{id}")
//    public Optional<Customer> getOne(@PathVariable int id){
// return customerservice.getOne(id);
//    }

//    @DeleteMapping("/deleteOne/{id}")
//    public void deleteOne(@PathVariable int id){
//         customerservice.deleteOne(id);
//    }

}
