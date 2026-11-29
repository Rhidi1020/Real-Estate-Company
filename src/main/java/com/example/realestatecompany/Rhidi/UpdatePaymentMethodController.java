package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class UpdatePaymentMethodController
{
    @javafx.fxml.FXML
    private ComboBox<String> PaymentMethodNameComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<Integer,UpdatePaymentMethod> paymentMethodIDTC;
    @javafx.fxml.FXML
    private TableColumn<String,UpdatePaymentMethod> paymentMethodNameTC;
    @javafx.fxml.FXML
    private TableColumn<String, UpdatePaymentMethod> statusTC;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TextField paymentMethodIDTextField;
    @javafx.fxml.FXML
    private TableColumn<String, UpdatePaymentMethod> descriptionTC;

    @javafx.fxml.FXML
    public void initialize() {
         paymentMethodIDTC.setCellValueFactory(new PropertyValueFactory<>("paymentMethodID"));
         paymentMethodNameTC.setCellValueFactory(new PropertyValueFactory<>("paymentMethodName"));
         statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));
         descriptionTC.setCellValueFactory(new PropertyValueFactory<>("description"));

         PaymentMethodNameComboBox.getItems().addAll("Cash","Bank Transfer","Mobile Banking");
         statusComboBox.getItems().addAll("Active","Inactive");

    }

    @javafx.fxml.FXML
    public void updatePaymentMethodOA(ActionEvent actionEvent) {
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
}