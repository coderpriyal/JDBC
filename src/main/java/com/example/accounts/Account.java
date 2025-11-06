package com.example.accounts;

import com.example.enums.AccountType;

import java.math.BigDecimal;

public abstract class Account {

    protected String accountNo;
    protected String customerId;
    protected AccountType accountType;
    protected BigDecimal balance;

    public Account(String accountNo, String customerId, AccountType accountType, BigDecimal balance) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = balance;
    }

    public abstract void deposit(BigDecimal amount);
    public abstract void withdraw(BigDecimal amount);

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
