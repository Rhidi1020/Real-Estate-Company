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
import java.time.LocalDate;
import java.util.ArrayList;

public class GeneratePaymentReceiptController
{
    @javafx.fxml.FXML
    private TableColumn<Float,GeneratePaymentReceipt> amountTC;
    @javafx.fxml.FXML
    private TextField paymentIDTextField;
    @javafx.fxml.FXML
    private TextField clientIDTextField;
    @javafx.fxml.FXML
    private TableColumn<Integer, GeneratePaymentReceipt> clientIDTC;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private TableColumn<String,GeneratePaymentReceipt> paymentMethodNameTC;
    @javafx.fxml.FXML
    private TableColumn<Integer, GeneratePaymentReceipt> paymentIDTC;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodNameComboBox;



    @javafx.fxml.FXML
    private DatePicker paymentDateDatePicker;

    ArrayList<GeneratePaymentReceipt> paymentReceiptList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        amountTC.setCellValueFactory(new PropertyValueFactory<>("amount"));
        clientIDTC.setCellValueFactory(new PropertyValueFactory<>("clientID"));
        paymentIDTC.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        paymentMethodNameTC.setCellValueFactory(new PropertyValueFactory<>("paymentMethodName"));

        paymentMethodNameComboBox.getItems().addAll("Cash","Bank Transfer","Mobile Banking");
    }

    @javafx.fxml.FXML
    public void generatePaymentReceiptOA(ActionEvent actionEvent) {

        int clientID = Integer.parseInt(clientIDTextField.getText());
        int paymentID = Integer.parseInt(paymentIDTextField.getText());
        float amount = Float.parseFloat(amountTextField.getText());
        String paymentMethodName = paymentMethodNameComboBox.getValue();
        LocalDate paymentDate = paymentDateDatePicker.getValue();

        //int clientID, int paymentID, float amount, String paymentMethodName, LocalDate paymentDate
        GeneratePaymentReceipt gpr= new GeneratePaymentReceipt(
                clientID,
                paymentID,
                amount,
                paymentMethodName,
                paymentDate
        );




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

    @javafx.fxml.FXML
    public void loadDataOA(ActionEvent actionEvent) {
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