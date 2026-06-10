package com.example.demo.service;

import com.example.demo.entity.Account;

import java.util.List;

public interface AccountService {
    Account getByEmail(String email);
    List<Account> getAll();
    Account getAccountByUsername(String username);
    Account saveAccount(Account account);
    void deleteAccount(long accountId);
    boolean checkEqualPassword(String rawPassword, String encodedPassword);
}
