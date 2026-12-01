package com.example.sample.model;

import info.shyamkumar.securedata.annotation.Masked;

public class User {

    private String name;

    @Masked(type = "EMAIL")
    private String email;

    @Masked(type = "PHONE")
    private String phone;

    @Masked(type = "CARD")
    private String cardNumber;

    @Masked(prefixLength = 0, suffixLength = 4, maskSymbol = '#')
    private String ssn;

    public User() {
    }

    public User(String name, String email, String phone, String cardNumber, String ssn) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.cardNumber = cardNumber;
        this.ssn = ssn;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }
}
