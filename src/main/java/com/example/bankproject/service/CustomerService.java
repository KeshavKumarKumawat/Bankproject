package com.example.bankproject.service;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.CustomerRequestDto;
import com.example.bankproject.dto.CustomerResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.myenum.CustomerType;
import com.example.bankproject.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerrepository;

    public CustomerResponseDto addAll(CustomerRequestDto customerRequest) {

        Customer customer=new Customer();
        customer.setName(customerRequest.getName());
        customer.setPhone(customerRequest.getPhone());
        customer.setEmail(customerRequest.getEmail());
        customer.setAddress(customerRequest.getAddress());
        customer.setRole(CustomerType.CUSTOMER);

        Customer customer1 = customerrepository.save(customer);

        CustomerResponseDto cust = new CustomerResponseDto();
//        cust.setId(customer1.getId());

        cust.setName(customer1.getName());
        cust.setPhone(customer1.getPhone());
        cust.setEmail(customer1.getEmail());
        cust.setAddress(customer1.getAddress());
        cust.setCreated_at(customer1.getCreated_at());

        return cust;
    }

    public Optional<Customer> getOne(int id){
        return customerrepository.findById(id);
    }

    public void delete(int id){
        customerrepository.deleteById(id);
    }


//    public Customer addAll(Customer customer){
//     return customerrepository.save(customer);
//    }
//
//    public List<Customer> getAll(){
//        return customerrepository.findAll();
//    }

//    public Optional<Customer> getOne(int id){
//        return customerrepository.findById(id);
//    }
//
//    public void deleteOne(int id){
//        customerrepository.deleteById(id);
//    }
}
