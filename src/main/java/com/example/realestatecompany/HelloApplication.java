package com.example.realestatecompany;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        //FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/com/example/realestatecompany/afia/project_manager/log-budget-expense.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Login-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Real Estate Comoany");
        stage.setScene(scene);
        stage.show();
    }

    //public static void main(String[] args) {
        //launch();
    }
