package com.bank.controller;

import com.bank.model.Account;
import com.bank.model.ChequeAccount;
import com.bank.model.Customer;
import com.bank.model.InterestBearing;
import com.bank.model.InvestmentAccount;
import com.bank.model.SavingsAccount;
import com.bank.view.AccountView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AccountController {
    private final AccountView view;
    private final Runnable onLogout;
    private Customer currentCustomer;
    private int accountCounter = 1;

    public AccountController(AccountView view, Customer customer, Runnable onLogout) {
        this.view = view;
        this.currentCustomer = customer;
        this.onLogout = onLogout;
        attachEvents();
        refreshView();
    }

    public void setCustomer(Customer customer) {
        this.currentCustomer = customer;
        refreshView();
    }

    private void attachEvents() {
        view.getOpenAccountButton().setOnAction(event -> handleOpenAccount());
        view.getDepositButton().setOnAction(event -> handleDeposit());
        view.getWithdrawButton().setOnAction(event -> handleWithdraw());
        view.getApplyInterestButton().setOnAction(event -> handleApplyMonthlyInterest());
        view.getLogoutButton().setOnAction(event -> {
            if (onLogout != null) {
                onLogout.run();
            }
        });
    }

    private void handleOpenAccount() {
        if (currentCustomer == null) {
            view.setStatusMessage("No active customer session.");
            return;
        }

        double initialAmount;
        try {
            initialAmount = Double.parseDouble(view.getAmountText());
        } catch (NumberFormatException e) {
            view.setStatusMessage("Enter a valid numeric amount.");
            return;
        }

        String type = view.getSelectedAccountType();
        String branch = view.getBranch().isEmpty() ? "Main Branch" : view.getBranch();
        String accountNumber = "ACC-" + (accountCounter++);

        try {
            Account newAccount;
            switch (type) {
                case "SAVINGS":
                    newAccount = new SavingsAccount(accountNumber, currentCustomer, branch, initialAmount);
                    break;
                case "INVESTMENT":
                    newAccount = new InvestmentAccount(accountNumber, currentCustomer, branch, initialAmount);
                    break;
                case "CHEQUE":
                    newAccount = new ChequeAccount(
                        accountNumber,
                        currentCustomer,
                        branch,
                        initialAmount,
                        view.getEmployerName(),
                        view.getCompanyAddress()
                    );
                    break;
                default:
                    view.setStatusMessage("Unsupported account type.");
                    return;
            }

            currentCustomer.addAccount(newAccount);
            view.clearTransactionInputs();
            view.setStatusMessage("Opened " + type + " account (" + accountNumber + ").");
            refreshView();
        } catch (IllegalArgumentException ex) {
            view.setStatusMessage(ex.getMessage());
        }
    }

    private void handleDeposit() {
        Account selected = getSelectedAccount();
        if (selected == null) {
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(view.getAmountText());
        } catch (NumberFormatException e) {
            view.setStatusMessage("Enter a valid deposit amount.");
            return;
        }

        if (selected.deposit(amount, "GUI deposit")) {
            view.clearTransactionInputs();
            view.setStatusMessage("Deposited BWP " + String.format(Locale.US, "%.2f", amount));
            refreshView();
        } else {
            view.setStatusMessage("Deposit failed. Amount must be greater than 0.");
        }
    }

    private void handleWithdraw() {
        Account selected = getSelectedAccount();
        if (selected == null) {
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(view.getAmountText());
        } catch (NumberFormatException e) {
            view.setStatusMessage("Enter a valid withdrawal amount.");
            return;
        }

        if (selected.withdraw(amount)) {
            view.clearTransactionInputs();
            view.setStatusMessage("Withdrew BWP " + String.format(Locale.US, "%.2f", amount));
            refreshView();
        } else {
            view.setStatusMessage("Withdrawal not permitted or insufficient balance.");
        }
    }

    private void handleApplyMonthlyInterest() {
        if (currentCustomer == null) {
            return;
        }

        int updatedCount = 0;
        for (Account acc : currentCustomer.getAccounts()) {
            if (acc instanceof InterestBearing) {
                ((InterestBearing) acc).applyMonthlyInterest();
                updatedCount++;
            }
        }

        view.setStatusMessage("Applied monthly interest to " + updatedCount + " account(s).");
        refreshView();
    }

    private Account getSelectedAccount() {
        if (currentCustomer == null || currentCustomer.getAccounts().isEmpty()) {
            view.setStatusMessage("No accounts available. Open an account first.");
            return null;
        }
        int index = view.getSelectedAccountIndex();
        if (index < 0 || index >= currentCustomer.getAccounts().size()) {
            view.setStatusMessage("Select an account from the list first.");
            return null;
        }
        return currentCustomer.getAccounts().get(index);
    }

    private void refreshView() {
        if (currentCustomer == null) {
            return;
        }
        view.setCustomerHeader(
            "Welcome, " + currentCustomer.getFirstName() + " " + currentCustomer.getSurname()
        );

        List<String> summaries = new ArrayList<>();
        for (Account acc : currentCustomer.getAccounts()) {
            summaries.add(
                acc.getClass().getSimpleName()
                    + " | " + acc.getAccountNumber()
                    + " | Branch: " + acc.getBranch()
                    + " | Balance: BWP " + String.format(Locale.US, "%.2f", acc.getBalance())
            );
        }
        view.setAccounts(summaries);
    }
}