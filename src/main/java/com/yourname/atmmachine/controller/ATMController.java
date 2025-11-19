package com.yourname.atmmachine.controller;

import com.yourname.atmmachine.dto.*;
import com.yourname.atmmachine.model.Account;
import com.yourname.atmmachine.service.ATMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/atm")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class ATMController {
    
    @Autowired
    private ATMService atmService;
    
    // 1. AUTHENTICATE USER (Login)
    @PostMapping("/authenticate")
    public ResponseEntity<ApiResponse> authenticate(@RequestBody AuthRequest request) {
        try {
            ApiResponse response = atmService.authenticate(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 2. CHECK BALANCE
    @PostMapping("/balance")
    public ResponseEntity<ApiResponse> checkBalance(@RequestBody AuthRequest request) {
        try {
            ApiResponse response = atmService.checkBalance(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 3. WITHDRAW MONEY
    @PostMapping("/withdraw")
    public ResponseEntity<ApiResponse> withdraw(@RequestBody TransactionRequest request) {
        try {
            ApiResponse response = atmService.withdraw(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 4. DEPOSIT MONEY
    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse> deposit(@RequestBody TransactionRequest request) {
        try {
            ApiResponse response = atmService.deposit(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 5. CHANGE PIN
    @PostMapping("/change-pin")
    public ResponseEntity<ApiResponse> changePin(@RequestBody PinChangeRequest request) {
        try {
            ApiResponse response = atmService.changePin(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 6. GET TRANSACTION HISTORY
    @PostMapping("/transactions")
    public ResponseEntity<ApiResponse> getTransactionHistory(@RequestBody AuthRequest request) {
        try {
            ApiResponse response = atmService.getTransactionHistory(request);
            return response.isSuccess() 
                ? ResponseEntity.ok(response)
                : ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 7. CREATE ACCOUNT (For Testing Only)
    @PostMapping("/create-account")
    public ResponseEntity<ApiResponse> createAccount(@RequestBody Account account) {
        try {
            ApiResponse response = atmService.createAccount(account);
            return response.isSuccess() 
                ? ResponseEntity.status(HttpStatus.CREATED).body(response)
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponse(false, "Error: " + e.getMessage(), null));
        }
    }
    
    // 8. HEALTH CHECK
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("ATM Backend is running!");
    }
}
