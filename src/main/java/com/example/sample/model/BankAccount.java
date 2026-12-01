package com.example.sample.model;

import info.shyamkumar.securedata.annotation.Masked;

public class BankAccount {

    private String accountHolder;
    private double balance;

    @Masked(prefixLength = 2, suffixLength = 4, maskSymbol = '*')
    private String accountNumber;

    @Masked(prefixLength = 0, suffixLength = 4, maskSymbol = 'X')
    private String panNumber;

    @Masked(type = "CARD")
    private String debitCard;

    @Masked(type = "PHONE")
    private String registeredPhone;

    @Masked(type = "EMAIL")
    private String registeredEmail;

    public BankAccount() {
    }

    public BankAccount(String accountHolder, double balance, String accountNumber,
                       String panNumber, String debitCard, String registeredPhone, String registeredEmail) {
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.panNumber = panNumber;
        this.debitCard = debitCard;
        this.registeredPhone = registeredPhone;
        this.registeredEmail = registeredEmail;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }

    public String getDebitCard() {
        return debitCard;
    }

    public void setDebitCard(String debitCard) {
        this.debitCard = debitCard;
    }

    public String getRegisteredPhone() {
        return registeredPhone;
    }

    public void setRegisteredPhone(String registeredPhone) {
        this.registeredPhone = registeredPhone;
    }

    public String getRegisteredEmail() {
        return registeredEmail;
    }

    public void setRegisteredEmail(String registeredEmail) {
        this.registeredEmail = registeredEmail;
    }
}
