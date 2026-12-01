package com.example.sample.controller;

import com.example.sample.model.BankAccount;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/banking")
public class BankingController {

    @GetMapping("/account")
    public BankAccount getAccountSummary() {
        return new BankAccount(
                "Shyam Kumar",
                125000.50,
                "123456789012",
                "ABCDE1234F",
                "5500000000004321",
                "9876543210",
                "shyam.bank@mybank.com"
        );
    }

    @GetMapping("/accounts")
    public List<BankAccount> getAllAccounts() {
        return List.of(
                new BankAccount("Shyam Kumar", 125000.50, "123456789012", "ABCDE1234F", "5500000000004321", "9876543210", "shyam.bank@mybank.com"),
                new BankAccount("Priya Nair", 84200.00, "987654321098", "PQRSX9876Z", "4111111111118765", "9123456789", "priya.nair@mybank.com")
        );
    }
}
