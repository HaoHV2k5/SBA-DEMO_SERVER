package com.example.demo.service;

import com.example.demo.entity.Account;
import com.example.demo.repository.AccountRepository;
import com.example.demo.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class AccountServiceImpl implements AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Account getByEmail(String email) {
        return accountRepository.findByEmail(email).get();
    }

    @Override
    public List<Account> getAll() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountByUsername(String username) {
        return accountRepository.findAccountByUsername(username);
    }

    @Override
    public Account saveAccount(Account account) {
        Account acc = accountRepository.findAccountByUsername(account.getUsername());
        if (acc == null) {

            accountRepository.save(account);
            Account savedAccount = accountRepository.findAccountByUsername(account.getUsername());
            savedAccount.setPasswordHash(passwordEncoder.encode(savedAccount.getPasswordHash()));
            accountRepository.save(savedAccount);

        }

        return null;
    }

    @Override
    public void deleteAccount(long accountId) {
        Account account = accountRepository.findById(accountId).orElse(null);
        if(account == null){
            return;
        }
        accountRepository.delete(account);
    }

    @Override
    public boolean checkEqualPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
