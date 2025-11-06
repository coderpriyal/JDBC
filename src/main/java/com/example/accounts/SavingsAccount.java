package com.example.accounts;

import com.example.enums.AccountType;

import java.math.BigDecimal;

public class SavingsAccount extends Account{

    public SavingsAccount(String accountNo, String customerId, AccountType accountType, BigDecimal balance) {
        super(accountNo, customerId, accountType, balance);
    }

    @Override
    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (balance.compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }
        balance = balance.subtract(amount);
    }
}
