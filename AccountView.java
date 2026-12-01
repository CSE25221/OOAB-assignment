package com.bank.view;

import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AccountView {
    private final VBox root;
    private final Label welcomeLabel;
    private final ListView<String> accountListView;
    private final ObservableList<String> accountItems;
    private final ComboBox<String> accountTypeBox;
    private final TextField branchField;
    private final TextField amountField;
    private final TextField employerField;
    private final TextField companyAddressField;
    private final Button openAccountButton;
    private final Button depositButton;
    private final Button withdrawButton;
    private final Button applyInterestButton;
    private final Button logoutButton;
    private final Label statusLabel;

    public AccountView() {
        welcomeLabel = new Label("Customer Accounts");
        welcomeLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        accountItems = FXCollections.observableArrayList();
        accountListView = new ListView<>(accountItems);
        accountListView.setPrefHeight(160);

        accountTypeBox = new ComboBox<>(
            FXCollections.observableArrayList("SAVINGS", "INVESTMENT", "CHEQUE")
        );
        accountTypeBox.getSelectionModel().selectFirst();

        branchField = new TextField();
        branchField.setPromptText("Branch (e.g., Main / Gaborone)");

        amountField = new TextField();
        amountField.setPromptText("Amount (BWP)");

        employerField = new TextField();
        employerField.setPromptText("Employer Name (Cheque only)");

        companyAddressField = new TextField();
        companyAddressField.setPromptText("Company Address (Cheque only)");

        openAccountButton = new Button("Open Account");
        depositButton = new Button("Deposit");
        withdrawButton = new Button("Withdraw");
        applyInterestButton = new Button("Apply Monthly Interest");
        logoutButton = new Button("Logout");
        statusLabel = new Label();

        HBox actionButtons = new HBox(8, openAccountButton, depositButton, withdrawButton);
        HBox secondaryButtons = new HBox(8, applyInterestButton, logoutButton);

        root = new VBox(
            8,
            welcomeLabel,
            new Label("Your Accounts"),
            accountListView,
            new Label("Account Type"),
            accountTypeBox,
            branchField,
            amountField,
            employerField,
            companyAddressField,
            actionButtons,
            secondaryButtons,
            statusLabel
        );
        root.setPadding(new Insets(16));
    }

    public Parent getView() {
        return root;
    }

    public String getSelectedAccountType() {
        return accountTypeBox.getValue();
    }

    public int getSelectedAccountIndex() {
        return accountListView.getSelectionModel().getSelectedIndex();
    }

    public String getBranch() {
        return branchField.getText().trim();
    }

    public String getAmountText() {
        return amountField.getText().trim();
    }

    public String getEmployerName() {
        return employerField.getText().trim();
    }

    public String getCompanyAddress() {
        return companyAddressField.getText().trim();
    }

    public Button getOpenAccountButton() {
        return openAccountButton;
    }

    public Button getDepositButton() {
        return depositButton;
    }

    public Button getWithdrawButton() {
        return withdrawButton;
    }

    public Button getApplyInterestButton() {
        return applyInterestButton;
    }

    public Button getLogoutButton() {
        return logoutButton;
    }

    public void setCustomerHeader(String headerText) {
        welcomeLabel.setText(headerText);
    }

    public void setAccounts(List<String> summaries) {
        accountItems.setAll(summaries);
    }

    public void setStatusMessage(String message) {
        statusLabel.setText(message);
    }

    public void clearTransactionInputs() {
        amountField.clear();
    }
}