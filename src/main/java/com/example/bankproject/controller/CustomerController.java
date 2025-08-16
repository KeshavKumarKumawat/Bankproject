package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.dto.CustomerRequestDto;
import com.example.bankproject.dto.CustomerResponseDto;
import com.example.bankproject.entity.Customer;
import com.example.bankproject.response.ApiResponse;
import com.example.bankproject.service.CustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/b1/customer")
@Tag(name = "Customer API" ,description = "Add , Fetch, Update,Delete")
public class CustomerController {

    @Autowired
    private CustomerService customerservice;



    @PostMapping("/addCustomer")
    public ResponseEntity<ApiResponse<CustomerResponseDto>> add(@Valid @RequestBody CustomerRequestDto customerRequest){
        CustomerResponseDto customerresponse=customerservice.addAll(customerRequest);
        ApiResponse<CustomerResponseDto> response=new ApiResponse<>(200,"Customer Response created successfully",customerresponse);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
//public ResponseEntity<Customer> findById(@PathVariable int id){
    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse<String>> findById(@PathVariable int id){
       Optional<Customer> customerResponse=customerservice.findById(id);
       ApiResponse response=new ApiResponse(200,"Customer get successfully",customerResponse);
//       return ResponseEntity.ok(response.get());
//       return new ResponseEntity<>(response,HttpStatus.OK);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<CustomerResponseDto>> update(@RequestBody CustomerRequestDto customerRequest, @PathVariable int id){
         CustomerResponseDto customerResponse=customerservice.update(customerRequest,id);
         ApiResponse<CustomerResponseDto> response=new ApiResponse<>(200,"Customer update successfully",customerResponse);
//        return ResponseEntity.ok(response);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

//    @PutMapping("/update/{id}")
//    public ResponseEntity<CustomerResponseDto> update(@RequestBody CustomerRequestDto customerRequest,@PathVariable int id){
//       CustomerResponseDto response=customerservice.update(customerRequest,id);
//       return ResponseEntity.status(HttpStatus.CREATED).body(response);
//    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable int id){
        String s1=customerservice.delete(id);
        ApiResponse<String> response=new ApiResponse<>(200,"Customer delete a particular id successfully",s1);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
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
