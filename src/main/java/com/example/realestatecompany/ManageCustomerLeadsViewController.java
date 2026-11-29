package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.CustomerLead;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ManageCustomerLeadsViewController
{
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>phoneCol;
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>locationCol;
    @javafx.fxml.FXML
    private TextField preferredLocationTextField;
    @javafx.fxml.FXML
    private TextField leadIdTextField;
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>addressCol;
    @javafx.fxml.FXML
    private TextField customerAddressTextField;
    @javafx.fxml.FXML
    private TextField customerNameTextField;
    @javafx.fxml.FXML
    private TableView manageCustomerLeadsTableView;
    @javafx.fxml.FXML
    private TableColumn<CustomerLead, Double> budgetCol;
    @javafx.fxml.FXML
    private TextField budgetTextField;
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>idCol;
    @javafx.fxml.FXML
    private TextField customerEmailTextField;
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>statusCol;
    @javafx.fxml.FXML
    private ComboBox <String>statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<CustomerLead, String> nameCol;
    @javafx.fxml.FXML
    private TableColumn <CustomerLead, String>emailCol;
    @javafx.fxml.FXML
    private TextField customerPhoneTextField;
    private ArrayList<CustomerLead> leadList;

    @javafx.fxml.FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("leadId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        emailCol.setCellValueFactory(new PropertyValueFactory<>("customerEmail"));
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("customerPhone"));
        addressCol.setCellValueFactory(new PropertyValueFactory<>("customerAddress"));
        budgetCol.setCellValueFactory(new PropertyValueFactory<>("budget"));
        locationCol.setCellValueFactory(new PropertyValueFactory<>("preferredLocation"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        statusComboBox.getItems().addAll("New", "Contacted", "Interested", "Follow-up","Closed");

        leadList = new ArrayList<>();
    }

    @javafx.fxml.FXML
    public void handleBackButton() {
    }
    @javafx.fxml.FXML
    public void handleDeleteLeadButton() {
    }

    @javafx.fxml.FXML
    public void handleAddLeadButton() {
    }

    @javafx.fxml.FXML
    public void handleUpdateStatus() {
    }
}