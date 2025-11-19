package com.yourname.atmmachine.dto;

public class TransactionRequest {
    
    private String accountNumber;
    private String pin;
    private Double amount;
    
    // Constructors
    public TransactionRequest() {}
    
    public TransactionRequest(String accountNumber, String pin, Double amount) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.amount = amount;
    }
    
    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getPin() {
        return pin;
    }
    
    public void setPin(String pin) {
        this.pin = pin;
    }
    
    public Double getAmount() {
        return amount;
    }
    
    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
