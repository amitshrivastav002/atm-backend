package com.yourname.atmmachine.service;

import com.yourname.atmmachine.dto.*;
import com.yourname.atmmachine.model.Account;
import com.yourname.atmmachine.model.Transaction;
import com.yourname.atmmachine.repository.AccountRepository;
import com.yourname.atmmachine.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ATMService {
    
    @Autowired
    private AccountRepository accountRepository;
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    // 1. AUTHENTICATE USER
    public ApiResponse authenticate(AuthRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        if (!account.getPin().equals(request.getPin())) {
            return new ApiResponse(false, "Invalid PIN", null);
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("accountHolderName", account.getAccountHolderName());
        data.put("accountNumber", account.getAccountNumber());
        
        return new ApiResponse(true, "Authentication successful", data);
    }
    
    // 2. CHECK BALANCE
    public ApiResponse checkBalance(AuthRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        if (!account.getPin().equals(request.getPin())) {
            return new ApiResponse(false, "Invalid PIN", null);
        }
        
        // Log transaction
        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            "BALANCE_INQUIRY",
            0.0,
            account.getBalance(),
            "SUCCESS"
        );
        transactionRepository.save(transaction);
        
        Map<String, Object> data = new HashMap<>();
        data.put("balance", account.getBalance());
        data.put("accountHolderName", account.getAccountHolderName());
        
        return new ApiResponse(true, "Balance retrieved successfully", data);
    }
    
    // 3. WITHDRAW MONEY
    @Transactional
    public ApiResponse withdraw(TransactionRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        // Validate PIN
        if (!account.getPin().equals(request.getPin())) {
            return new ApiResponse(false, "Invalid PIN", null);
        }
        
        // Validate amount
        if (request.getAmount() <= 0) {
            return new ApiResponse(false, "Invalid amount", null);
        }
        
        // Check sufficient balance
        if (account.getBalance() < request.getAmount()) {
            // Log failed transaction
            Transaction transaction = new Transaction(
                account.getAccountNumber(),
                "WITHDRAW",
                request.getAmount(),
                account.getBalance(),
                "FAILED"
            );
            transactionRepository.save(transaction);
            
            return new ApiResponse(false, "Insufficient balance", null);
        }
        
        // Process withdrawal
        account.setBalance(account.getBalance() - request.getAmount());
        accountRepository.save(account);
        
        // Log successful transaction
        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            "WITHDRAW",
            request.getAmount(),
            account.getBalance(),
            "SUCCESS"
        );
        transactionRepository.save(transaction);
        
        Map<String, Object> data = new HashMap<>();
        data.put("withdrawnAmount", request.getAmount());
        data.put("remainingBalance", account.getBalance());
        
        return new ApiResponse(true, "Withdrawal successful", data);
    }
    
    // 4. DEPOSIT MONEY
    @Transactional
    public ApiResponse deposit(TransactionRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        // Validate PIN
        if (!account.getPin().equals(request.getPin())) {
            return new ApiResponse(false, "Invalid PIN", null);
        }
        
        // Validate amount
        if (request.getAmount() <= 0) {
            return new ApiResponse(false, "Invalid amount", null);
        }
        
        // Process deposit
        account.setBalance(account.getBalance() + request.getAmount());
        accountRepository.save(account);
        
        // Log transaction
        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            "DEPOSIT",
            request.getAmount(),
            account.getBalance(),
            "SUCCESS"
        );
        transactionRepository.save(transaction);
        
        Map<String, Object> data = new HashMap<>();
        data.put("depositedAmount", request.getAmount());
        data.put("newBalance", account.getBalance());
        
        return new ApiResponse(true, "Deposit successful", data);
    }
    
    // 5. CHANGE PIN
    @Transactional
    public ApiResponse changePin(PinChangeRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        // Validate old PIN
        if (!account.getPin().equals(request.getOldPin())) {
            return new ApiResponse(false, "Invalid old PIN", null);
        }
        
        // Validate new PIN
        if (request.getNewPin() == null || request.getNewPin().length() != 4) {
            return new ApiResponse(false, "PIN must be 4 digits", null);
        }
        
        // Update PIN
        account.setPin(request.getNewPin());
        accountRepository.save(account);
        
        // Log transaction
        Transaction transaction = new Transaction(
            account.getAccountNumber(),
            "PIN_CHANGE",
            0.0,
            account.getBalance(),
            "SUCCESS"
        );
        transactionRepository.save(transaction);
        
        return new ApiResponse(true, "PIN changed successfully", null);
    }
    
    // 6. GET TRANSACTION HISTORY
    public ApiResponse getTransactionHistory(AuthRequest request) {
        Account account = accountRepository.findByAccountNumber(request.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        
        // Validate PIN
        if (!account.getPin().equals(request.getPin())) {
            return new ApiResponse(false, "Invalid PIN", null);
        }
        
        // Get last 10 transactions
        List<Transaction> transactions = transactionRepository
                .findByAccountNumberOrderByTransactionDateDesc(request.getAccountNumber());
        
        return new ApiResponse(true, "Transaction history retrieved", transactions);
    }
    
    // 7. CREATE NEW ACCOUNT (for testing)
    public ApiResponse createAccount(Account account) {
        if (accountRepository.existsByAccountNumber(account.getAccountNumber())) {
            return new ApiResponse(false, "Account already exists", null);
        }
        
        Account savedAccount = accountRepository.save(account);
        return new ApiResponse(true, "Account created successfully", savedAccount);
    }
}
