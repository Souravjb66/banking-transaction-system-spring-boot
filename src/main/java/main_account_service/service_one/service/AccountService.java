package main_account_service.service_one.service;

import main_account_service.service_one.dto.AccountDto;
import main_account_service.service_one.models.Accounts;
import main_account_service.service_one.repositories.AccountsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountsRepository accountsRepository;
    public AccountService(AccountsRepository accountsRepository) {
        this.accountsRepository = accountsRepository;
    }
    public void CreateAccount(AccountDto  accountDto){
        System.out.println("balance"+ accountDto.getBalance());
        Accounts accounts = new Accounts();
        accounts.setName(accountDto.getName());
        accounts.setAccount_no(accountDto.getAccount_no());
        accounts.setIfsc_code(accountDto.getIfsc_code());
        accounts.setPin_code(accountDto.getPin_code());
        accounts.setBalance(accountDto.getBalance());
        accountsRepository.save(accounts);
        System.out.println("saved");

    }
    public Optional<Accounts> getAccounts(String id){
        return accountsRepository.findById(id);

    }


}
