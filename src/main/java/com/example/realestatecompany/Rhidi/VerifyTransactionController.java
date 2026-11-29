package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;

public class VerifyTransactionController
{
    @javafx.fxml.FXML
    private TableColumn<String,VerifyTransaction> paymentMethodTC;
    @javafx.fxml.FXML
    private TableColumn<LocalDate,VerifyTransaction> transactionDateTC;
    @javafx.fxml.FXML
    private TextArea statusTextArea;
    @javafx.fxml.FXML
    private TextField clientIDTextField;
    @javafx.fxml.FXML
    private TableColumn<Integer, VerifyTransaction> clientIDTC;
    @javafx.fxml.FXML
    private TextField transactionIDTextField;
    @javafx.fxml.FXML
    private TableColumn<String, VerifyTransaction> statusTC;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodComboBox;
    @javafx.fxml.FXML
    private TableColumn<Instant, VerifyTransaction> transactionIDTC;
    @javafx.fxml.FXML
    private DatePicker TransactionDateDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        paymentMethodTC.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        transactionDateTC.setCellValueFactory(new PropertyValueFactory<>("transactionDate"));
        clientIDTC.setCellValueFactory(new PropertyValueFactory<>("clientId"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        paymentMethodComboBox.getItems().addAll("Cash","Bank Transfer","Mobile Banking");

    }

    @javafx.fxml.FXML
    public void verifyTransactionOA(ActionEvent actionEvent) {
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

    public void errorAlert(String s){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(s);
        a.showAndWait();
    }
    public void informationAlert(String s) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(s);
        a.showAndWait();
    }
}