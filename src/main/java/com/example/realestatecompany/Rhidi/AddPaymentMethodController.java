package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class AddPaymentMethodController
{
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TextField paymentMethodIDTextField;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodNameComboBox;

    ArrayList<AddPaymentMethod> paymentMethodArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        statusComboBox.getItems().addAll("Active" , "Inactive");
        paymentMethodNameComboBox.getItems().addAll("Cash","Bank Transfer","Mobile Banking");

    }


    @javafx.fxml.FXML
    public void addPaymentMethodOA(ActionEvent actionEvent) {

        String paymentMethodName = paymentMethodIDTextField.getText();
        String description = descriptionTextArea.getText();


    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("AccountantDashboard-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Accountant Dashboard");
        stage.setScene(scene);
        stage.show();
    }

}