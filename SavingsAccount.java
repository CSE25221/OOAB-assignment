package com.bank.model;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MONTHLY_INTEREST_RATE = 0.0005; // 0.05%

    public SavingsAccount(String accountNumber, Customer customer, String branch, double initialBalance) {
        super(accountNumber, customer, branch, initialBalance);
    }

    @Override
    public boolean withdraw(double amount) {
        // Savings accounts do not allow withdrawals
        return false;
    }

    @Override
    public double calculateMonthlyInterest() {
        return balance * MONTHLY_INTEREST_RATE;
    }

    @Override
    public void applyMonthlyInterest() {
        balance += calculateMonthlyInterest();
    }
}
