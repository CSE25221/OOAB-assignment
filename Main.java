package com.bank;

import com.bank.controller.AccountController;
import com.bank.controller.LoginController;
import com.bank.view.AccountView;
import com.bank.view.LoginView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        LoginView loginView = new LoginView();
        AccountView accountView = new AccountView();

        Scene scene = new Scene(loginView.getView(), 520, 480);

        new AccountController(accountView, null, () -> scene.setRoot(loginView.getView()));

        new LoginController(loginView, customer -> {
            new AccountController(accountView, customer, () -> scene.setRoot(loginView.getView()));
            scene.setRoot(accountView.getView());
        });

        primaryStage.setTitle("CSE202 Banking System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}