package com.example.demo.controller;


import com.example.demo.dto.request.LoginRequest;
import com.example.demo.dto.response.ApiResponseDTO;
import com.example.demo.entity.Account;
import com.example.demo.security.JwtTokenProvider;
import com.example.demo.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private AccountService accountService;

    @Autowired
    private  JwtTokenProvider jwtUtil;
//    public AuthController(JwtTokenProvider jwtUtil) {
//        this.jwtUtil = jwtUtil;
//    }

    @PostMapping("login")
    public ResponseEntity<ApiResponseDTO<String>> login(@RequestBody LoginRequest loginRequest) {
        var acc = accountService.getAccountByUsername(loginRequest.getUsername());
        if (acc == null || !accountService.checkEqualPassword(loginRequest.getPassword(), acc.getPasswordHash())) {
            return ResponseEntity.ok(ApiResponseDTO.error(401, "Login Failed"));
        }

        return ResponseEntity.ok(ApiResponseDTO.success(200,"Login Successful", jwtUtil.generateToken(acc.getUsername(), acc.getRole().getRoleName())));
    }


    @PostMapping("/register")
    public ResponseEntity<ApiResponseDTO<Account>> register(@RequestBody Account account) {
        return ResponseEntity.ok(ApiResponseDTO.success(200,"Login Successful", accountService.saveAccount(account)));

    }
}
