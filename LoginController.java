package com.bank.controller;

import com.bank.model.Customer;
import com.bank.view.LoginView;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class LoginController {
    private final LoginView view;
    private final Consumer<Customer> onLoginSuccess;
    private final Map<String, String> credentials = new HashMap<>();
    private final Map<String, Customer> customersByUsername = new HashMap<>();

    public LoginController(LoginView view, Consumer<Customer> onLoginSuccess) {
        this.view = view;
        this.onLoginSuccess = onLoginSuccess;
        seedSampleUsers();
        attachEvents();
    }

    private void seedSampleUsers() {
        Customer demoCustomer = new Customer("C001", "Thabo", "Motsumi", "Gaborone");
        customersByUsername.put("thabo", demoCustomer);
        credentials.put("thabo", "pass123");
    }

    private void attachEvents() {
        view.getLoginButton().setOnAction(event -> handleLogin());
    }

    private void handleLogin() {
        String username = view.getUsername();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            view.setStatusMessage("Please enter both username and password.");
            return;
        }

        String expectedPassword = credentials.get(username);
        if (expectedPassword != null && expectedPassword.equals(password)) {
            Customer loggedInCustomer = customersByUsername.get(username);
            view.setStatusMessage("");
            view.clearInputs();
            if (onLoginSuccess != null) {
                onLoginSuccess.accept(loggedInCustomer);
            }
        } else {
            view.setStatusMessage("Invalid username or password.");
        }
    }
}