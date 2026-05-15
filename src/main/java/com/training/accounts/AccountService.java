package com.training.accounts;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public void create(Account account){
        this.accountRepository.save(account);
    }
    public List<Account> search(){
        return this.accountRepository.findAll();
    }
}
