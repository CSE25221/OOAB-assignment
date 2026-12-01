package com.bank.model;

public class ChequeAccount extends Account {
    private String employerName;
    private String companyAddress;

    public ChequeAccount(
            String accountNumber,
            Customer customer,
            String branch,
            double initialBalance,
            String employerName,
            String companyAddress
    ) {
        super(accountNumber, customer, branch, initialBalance);
        if (employerName == null || employerName.isBlank() || companyAddress == null || companyAddress.isBlank()) {
            throw new IllegalArgumentException("Cheque account requires employer name and company address.");
        }
        this.employerName = employerName;
        this.companyAddress = companyAddress;
    }

    public String getEmployerName() {
        return employerName;
    }

    public void setEmployerName(String employerName) {
        this.employerName = employerName;
    }

    public String getCompanyAddress() {
        return companyAddress;
    }

    public void setCompanyAddress(String companyAddress) {
        this.companyAddress = companyAddress;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}
