package com.bank.model;

public abstract class Account {
    private final String accountNumber;
    private final Customer customer;
    private String branch;
    protected double balance;

    protected Account(String accountNumber, Customer customer, String branch, double initialBalance) {
        if (customer == null) {
            throw new IllegalArgumentException("An account must belong to a customer.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.branch = branch;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public double getBalance() {
        return balance;
    }

    // Overloaded deposit methods
    public boolean deposit(double amount) {
        return deposit(amount, "Standard deposit");
    }

    public boolean deposit(double amount, String description) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public abstract boolean withdraw(double amount);
}
