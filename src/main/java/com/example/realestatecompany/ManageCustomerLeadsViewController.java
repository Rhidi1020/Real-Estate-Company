package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.CustomerLead;
import com.example.realestatecompany.salesExecutive.FileManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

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
    private TableView<CustomerLead> manageCustomerLeadsTableView;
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

        leadList = FileManager.loadList(FileManager.CUSTOMER_LEADS_FILE);
        refreshTable();
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    @javafx.fxml.FXML
    public void handleDeleteLeadButton() {
        CustomerLead selected = manageCustomerLeadsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a lead from the table to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Lead", "Delete lead " + selected.getLeadId() + " (" + selected.getCustomerName() + ")?")) {
            leadList.remove(selected);
            FileManager.saveList(FileManager.CUSTOMER_LEADS_FILE, leadList);
            refreshTable();
            clearFields();
        }
    }

    @javafx.fxml.FXML
    public void handleAddLeadButton() {
        String leadId = leadIdTextField.getText().trim();
        if (ViewUtil.isEmpty(leadId)) {
            ViewUtil.showError("Missing Field", "Lead ID cannot be empty.");
            return;
        }
        if (findLead(leadId) != null) {
            ViewUtil.showError("Duplicate ID", "A lead with ID " + leadId + " already exists.");
            return;
        }
        Double budget = validateProfileFields();
        if (budget == null) return;

        String status = statusComboBox.getValue() == null ? "New" : statusComboBox.getValue();
        CustomerLead lead = new CustomerLead(budget,
                customerAddressTextField.getText().trim(),
                customerEmailTextField.getText().trim(),
                customerNameTextField.getText().trim(),
                customerPhoneTextField.getText().trim(),
                leadId,
                preferredLocationTextField.getText().trim(),
                status);
        leadList.add(lead);
        FileManager.saveList(FileManager.CUSTOMER_LEADS_FILE, leadList);
        refreshTable();
        clearFields();
        ViewUtil.showInfo("Lead Added", "Customer lead " + leadId + " saved with status \"" + status + "\".");
    }

    /** Updates the profile and preferences (all fields except the ID) of the selected lead. */
    @javafx.fxml.FXML
    public void handleUpdateProfileButton() {
        CustomerLead selected = manageCustomerLeadsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a lead from the table to update.");
            return;
        }
        Double budget = validateProfileFields();
        if (budget == null) return;

        selected.setCustomerName(customerNameTextField.getText().trim());
        selected.setCustomerEmail(customerEmailTextField.getText().trim());
        selected.setCustomerPhone(customerPhoneTextField.getText().trim());
        selected.setCustomerAddress(customerAddressTextField.getText().trim());
        selected.setBudget(budget);
        selected.setPreferredLocation(preferredLocationTextField.getText().trim());
        if (statusComboBox.getValue() != null) selected.setStatus(statusComboBox.getValue());

        FileManager.saveList(FileManager.CUSTOMER_LEADS_FILE, leadList);
        refreshTable();
        ViewUtil.showInfo("Lead Updated", "Profile of lead " + selected.getLeadId() + " updated.");
    }

    @javafx.fxml.FXML
    public void handleUpdateStatus() {
        CustomerLead selected = manageCustomerLeadsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a lead from the table first.");
            return;
        }
        if (statusComboBox.getValue() == null) {
            ViewUtil.showWarning("No Status", "Please select a new status.");
            return;
        }
        selected.setStatus(statusComboBox.getValue());
        FileManager.saveList(FileManager.CUSTOMER_LEADS_FILE, leadList);
        refreshTable();
        ViewUtil.showInfo("Status Updated", "Lead " + selected.getLeadId() + " is now \"" + selected.getStatus() + "\".");
    }

    /** Clicking a row copies the lead into the form so it can be edited. */
    @javafx.fxml.FXML
    public void handleTableClick(MouseEvent event) {
        CustomerLead selected = manageCustomerLeadsTableView.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        leadIdTextField.setText(selected.getLeadId());
        customerNameTextField.setText(selected.getCustomerName());
        customerEmailTextField.setText(selected.getCustomerEmail());
        customerPhoneTextField.setText(selected.getCustomerPhone());
        customerAddressTextField.setText(selected.getCustomerAddress());
        budgetTextField.setText(String.valueOf(selected.getBudget()));
        preferredLocationTextField.setText(selected.getPreferredLocation());
        statusComboBox.setValue(selected.getStatus());
    }

    /** Validates name, email, phone, address, location and budget. Returns the budget or null if invalid. */
    private Double validateProfileFields() {
        if (ViewUtil.isEmpty(customerNameTextField.getText()) || ViewUtil.isEmpty(customerEmailTextField.getText())
                || ViewUtil.isEmpty(customerPhoneTextField.getText()) || ViewUtil.isEmpty(customerAddressTextField.getText())
                || ViewUtil.isEmpty(budgetTextField.getText()) || ViewUtil.isEmpty(preferredLocationTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Please fill in all customer fields.");
            return null;
        }
        if (!ViewUtil.isValidEmail(customerEmailTextField.getText())) {
            ViewUtil.showError("Invalid Email", "Please enter a valid email address (e.g. name@mail.com).");
            return null;
        }
        if (!ViewUtil.isValidPhone(customerPhoneTextField.getText())) {
            ViewUtil.showError("Invalid Phone", "Phone must be 11 digits and start with 01 (e.g. 01712345678).");
            return null;
        }
        double budget;
        try {
            budget = Double.parseDouble(budgetTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Budget", "Budget must be a number.");
            return null;
        }
        if (budget <= 0) {
            ViewUtil.showError("Invalid Budget", "Budget must be greater than 0.");
            return null;
        }
        return budget;
    }

    private CustomerLead findLead(String leadId) {
        for (CustomerLead lead : leadList) {
            if (lead.getLeadId().equalsIgnoreCase(leadId)) return lead;
        }
        return null;
    }

    private void refreshTable() {
        manageCustomerLeadsTableView.getItems().setAll(leadList);
        manageCustomerLeadsTableView.refresh();
    }

    private void clearFields() {
        leadIdTextField.clear();
        customerNameTextField.clear();
        customerEmailTextField.clear();
        customerPhoneTextField.clear();
        customerAddressTextField.clear();
        budgetTextField.clear();
        preferredLocationTextField.clear();
        statusComboBox.setValue(null);
    }
}
