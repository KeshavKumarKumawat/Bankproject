package com.example.bankproject.controller;

import com.example.bankproject.dto.AccountRequestDto;
import com.example.bankproject.dto.AccountResponseDto;
import com.example.bankproject.entity.Account;
import com.example.bankproject.response.ApiResponse;
import com.example.bankproject.service.AccountService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/b1/account")
@Tag(name = "Account API" ,description = "Add , Fetch, Update,Delete")
public class AccountController {

    @Autowired
    private AccountService accountservice;

    // dto mapping

    @Operation(
            summary = "Create a account",
            description = "Create a account with a proper formalty"
    )

    @ApiResponses(value = {
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Create account successfully"),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500", description = "Internal server error"),
    })

    @PostMapping("/addAccount")
    public ResponseEntity<ApiResponse<AccountResponseDto>> add(@RequestBody AccountRequestDto accountRequest){
       AccountResponseDto accountResponse=accountservice.addAll(accountRequest);
       ApiResponse<AccountResponseDto> response=new ApiResponse<>(200,"Account created successfully",accountResponse);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }



    @GetMapping("/get/{id}")
    public ResponseEntity<ApiResponse<String>> findById(@PathVariable int id){
        Optional<Account> accountResponse=accountservice.findById(id);
        ApiResponse<String> response=new ApiResponse(200,"Get id successfully",accountResponse);
//        return ResponseEntity.ok(response.get());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
//          return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<AccountResponseDto>> update(@RequestBody AccountRequestDto accountRequest,@PathVariable int id){
       AccountResponseDto accountResponse=accountservice.update(accountRequest,id);
       ApiResponse<AccountResponseDto> response=new ApiResponse<>(200,"Update account successfully",accountResponse);
       return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable int id){
         String s1=accountservice.delete(id);
         ApiResponse<String> response=new ApiResponse<>(200,"Delete successfully",s1);
         return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }











//    @PostMapping("/add")
//    public Account addAll(@RequestBody Account account){
//        return accountservice.addAll(account);
//    }
//
//    @GetMapping("/get")
//    public List<Account> getAll(){
//        return accountservice.getAll();
//    }
//
//    @GetMapping("/getone/{id}")
//    public Optional<Account> getOne(@PathVariable int id){
//        return accountservice.getOne(id);
//    }
//
//    @DeleteMapping("/deleteone/{id}")
//    public void deleteOne(@PathVariable int id){
//         accountservice.deleteOne(id);
//    }
//
//    @DeleteMapping("/delete")
//    public void deleteAll(Account account){
//   accountservice.deleteAll(account);
//    }
//
//    @PutMapping("/update/{id}")
//    public Account updateOne(@RequestBody Account account,@PathVariable int id){
//        return accountservice.updateOne(account,id);
//    }
 }
