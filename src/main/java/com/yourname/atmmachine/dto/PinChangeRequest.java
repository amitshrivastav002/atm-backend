package com.yourname.atmmachine.dto;

public class PinChangeRequest {
    
    private String accountNumber;
    private String oldPin;
    private String newPin;
    
    // Constructors
    public PinChangeRequest() {}
    
    public PinChangeRequest(String accountNumber, String oldPin, String newPin) {
        this.accountNumber = accountNumber;
        this.oldPin = oldPin;
        this.newPin = newPin;
    }
    
    // Getters and Setters
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    public String getOldPin() {
        return oldPin;
    }
    
    public void setOldPin(String oldPin) {
        this.oldPin = oldPin;
    }
    
    public String getNewPin() {
        return newPin;
    }
    
    public void setNewPin(String newPin) {
        this.newPin = newPin;
    }
}
