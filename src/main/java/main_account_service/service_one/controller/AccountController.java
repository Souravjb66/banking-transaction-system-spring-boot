package main_account_service.service_one.controller;

import main_account_service.service_one.dto.AccountDto;
import main_account_service.service_one.dto.TransactionDto;
import main_account_service.service_one.models.Accounts;
import main_account_service.service_one.service.AccountService;
import main_account_service.service_one.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/account")
public class AccountController {
    private final AccountService accountService;
    private final TransactionService transactionService;
    public AccountController(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }


//    @GetMapping("/get-account")
//    public Optional<Accounts> getAccount(@PathVariable String id){
//
//
//    }
//    @GetMapping("/get/all/accounts/{userId}")
//    public Optional<List<Accounts>> getAllUserAccounts(@PathVariable String userId){
//
//    }
    @PostMapping("/create/account")
    public void CreateAccount(@RequestBody AccountDto accountDto) {
        this.accountService.CreateAccount(accountDto);
        System.out.println("account created successfully");

    }
    @PostMapping("/send/money")
    public void depositMoney(@RequestBody TransactionDto dto){
        transactionService.InitiateTransaction(dto);
        System.out.println("depositMoney");

    }


}
