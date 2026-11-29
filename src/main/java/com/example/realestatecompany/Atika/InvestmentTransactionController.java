package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.InvestmentTransaction;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

public class InvestmentTransactionController
{
    @javafx.fxml.FXML
    private DatePicker PaymentDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,String> ReferenceCol;
    @javafx.fxml.FXML
    private Text MeetingRoomManagementTableView;
    @javafx.fxml.FXML
    private TextField ProjectTextField;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,String> DateCol;
    @javafx.fxml.FXML
    private TextField AmountTextField;
    @javafx.fxml.FXML
    private ComboBox<String> TransactionTypeComboBox;
    @javafx.fxml.FXML
    private TextField ReferenceNumberTextField;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,Double> AmountCol;
    @javafx.fxml.FXML
    private TableView<InvestmentTransaction> TransactionTableView;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,String> TypeCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,String> TransactionIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> PaymentMethodComboBox;
    @javafx.fxml.FXML
    private TableColumn<InvestmentTransaction,String> MethodCol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleSearchTransactionButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSaveTransactionButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleViewTransactionButton(ActionEvent actionEvent) {
    }
}