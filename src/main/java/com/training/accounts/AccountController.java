package com.training.accounts;

import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    private void create(@RequestBody Account account){
        this.accountService.create(account);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    private List<Account> search(){
        return this.accountService.search();
    }
}
