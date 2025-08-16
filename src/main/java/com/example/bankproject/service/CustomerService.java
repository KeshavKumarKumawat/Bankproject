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

        CustomerResponseDto customer2 = new CustomerResponseDto();

        customer2.setName(customer1.getName());
        customer2.setPhone(customer1.getPhone());
        customer2.setEmail(customer1.getEmail());
        customer2.setAddress(customer1.getAddress());
        customer2.setRole(customer1.getRole());

        return customer2;
    }

    public Optional<Customer> findById(int id){
        return customerrepository.findById(id);
    }


//    public CustomerResponseDto update(CustomerRequestDto customerRequest,int id){
//        CustomerRequestDto ardto=customerrepository.findById(id).get();
//       if(ardto!=null){
//           ardto.setName(customerRequest.getName());
//           ardto.setAddress(customerRequest.getAddress());
//           ardto.setEmail(customerRequest.getEmail());
//           ardto.setPhone(customerRequest.getPhone());
//
//           return customerrepository.save(ardto);
//       }
//         return null;
//    }


 public CustomerResponseDto update(CustomerRequestDto customerRequest,int id){
     Customer customer = customerrepository.findById(id)
             .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
     customer.setEmail(customerRequest.getEmail());
     Customer updated=customerrepository.save(customer);
     CustomerResponseDto customer1=new CustomerResponseDto();
     customer1.setName(updated.getName());
     customer1.setEmail(updated.getEmail());
     customer1.setAddress(updated.getAddress());

     return customer1;
 }

    public String delete(int id){
        customerrepository.deleteById(id);
        return "Data Deleted Successfully";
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
