package com.bank.model;

public class InvestmentAccount extends Account implements InterestBearing {
    public static final double MINIMUM_OPENING_DEPOSIT = 500.00; // BWP 500.00
    private static final double MONTHLY_INTEREST_RATE = 0.05; // 5%

    public InvestmentAccount(String accountNumber, Customer customer, String branch, double initialDeposit) {
        super(accountNumber, customer, branch, initialDeposit);
        if (initialDeposit < MINIMUM_OPENING_DEPOSIT) {
            throw new IllegalArgumentException(
                "Investment account requires an initial deposit of at least BWP " + MINIMUM_OPENING_DEPOSIT
            );
        }
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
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
