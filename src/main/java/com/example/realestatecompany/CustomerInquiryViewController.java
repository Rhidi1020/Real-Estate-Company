package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.CustomerInquiry;
import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;

/** Goal-3: Log and respond to customer property inquiries and follow-up status. */
public class CustomerInquiryViewController
{
    @javafx.fxml.FXML
    private TextField inquiryIdTextField;
    @javafx.fxml.FXML
    private TextField customerIdTextField;
    @javafx.fxml.FXML
    private TextField customerNameTextField;
    @javafx.fxml.FXML
    private TextField contactInfoTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private TextField questionTextField;
    @javafx.fxml.FXML
    private TextField responseTextField;
    @javafx.fxml.FXML
    private ComboBox<String> inquiryStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TableView<CustomerInquiry> inquiryTableView;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> inquiryIdCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> customerIdCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> customerNameCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> contactInfoCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> questionCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> responseCol;
    @javafx.fxml.FXML
    private TableColumn<CustomerInquiry, String> inquiryStatusCol;

    private ArrayList<CustomerInquiry> inquiryList;

    @javafx.fxml.FXML
    public void initialize() {
        inquiryIdCol.setCellValueFactory(new PropertyValueFactory<>("inquiryId"));
        customerIdCol.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        contactInfoCol.setCellValueFactory(new PropertyValueFactory<>("contactInfo"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        questionCol.setCellValueFactory(new PropertyValueFactory<>("question"));
        responseCol.setCellValueFactory(new PropertyValueFactory<>("response"));
        inquiryStatusCol.setCellValueFactory(new PropertyValueFactory<>("inquiryStatus"));

        inquiryStatusComboBox.getItems().addAll("Pending", "Responded", "Follow-up Required", "Closed");
        filterStatusComboBox.getItems().addAll("All", "Pending", "Responded", "Follow-up Required", "Closed");

        ArrayList<PropertyListing> properties = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        for (PropertyListing p : properties) propertyIdComboBox.getItems().add(p.getPropertyId());

        inquiryList = FileManager.loadList(FileManager.CUSTOMER_INQUIRIES_FILE);
        inquiryTableView.getItems().setAll(inquiryList);
    }

    @javafx.fxml.FXML
    public void handleLogInquiryButton() {
        String id = inquiryIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(customerIdTextField.getText())
                || ViewUtil.isEmpty(customerNameTextField.getText()) || ViewUtil.isEmpty(contactInfoTextField.getText())
                || ViewUtil.isEmpty(questionTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Inquiry ID, Customer ID, Name, Contact Info and Question are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null) {
            ViewUtil.showError("No Property", "Please select the property the customer is asking about.");
            return;
        }
        for (CustomerInquiry inq : inquiryList) {
            if (inq.getInquiryId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "An inquiry with ID " + id + " already exists.");
                return;
            }
        }
        String response = ViewUtil.isEmpty(responseTextField.getText()) ? "N/A" : responseTextField.getText().trim();
        String status = response.equals("N/A") ? "Pending" : "Responded";

        inquiryList.add(new CustomerInquiry(contactInfoTextField.getText().trim(), customerIdTextField.getText().trim(),
                customerNameTextField.getText().trim(), id, status, propertyIdComboBox.getValue(),
                questionTextField.getText().trim(), response));
        saveAndRefresh();
        clearFields();
        ViewUtil.showInfo("Inquiry Logged", "Inquiry " + id + " logged as \"" + status + "\".");
    }

    @javafx.fxml.FXML
    public void handleRespondButton() {
        CustomerInquiry selected = inquiryTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an inquiry from the table.");
            return;
        }
        if (ViewUtil.isEmpty(responseTextField.getText())) {
            ViewUtil.showError("Missing Response", "Please type a response for the customer.");
            return;
        }
        if (inquiryStatusComboBox.getValue() == null) {
            ViewUtil.showError("No Status", "Please select a follow-up status.");
            return;
        }
        if (inquiryStatusComboBox.getValue().equals("Pending")) {
            ViewUtil.showError("Invalid Status", "A responded inquiry cannot stay \"Pending\". Choose Responded, Follow-up Required or Closed.");
            return;
        }
        selected.setResponse(responseTextField.getText().trim());
        selected.setInquiryStatus(inquiryStatusComboBox.getValue());
        saveAndRefresh();
        ViewUtil.showInfo("Response Saved", "Inquiry " + selected.getInquiryId() + " is now \"" + selected.getInquiryStatus() + "\".");
    }

    @javafx.fxml.FXML
    public void handleFilterButton() {
        String status = filterStatusComboBox.getValue();
        if (status == null) {
            ViewUtil.showWarning("No Filter", "Please choose a status to filter by.");
            return;
        }
        ArrayList<CustomerInquiry> filtered = new ArrayList<>();
        for (CustomerInquiry inq : inquiryList) {
            if (status.equals("All") || inq.getInquiryStatus().equals(status)) filtered.add(inq);
        }
        inquiryTableView.getItems().setAll(filtered);
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        CustomerInquiry selected = inquiryTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an inquiry to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Inquiry", "Delete inquiry " + selected.getInquiryId() + "?")) {
            inquiryList.remove(selected);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleTableClick(MouseEvent event) {
        CustomerInquiry s = inquiryTableView.getSelectionModel().getSelectedItem();
        if (s == null) return;
        inquiryIdTextField.setText(s.getInquiryId());
        customerIdTextField.setText(s.getCustomerId());
        customerNameTextField.setText(s.getCustomerName());
        contactInfoTextField.setText(s.getContactInfo());
        propertyIdComboBox.setValue(s.getPropertyId());
        questionTextField.setText(s.getQuestion());
        responseTextField.setText(s.getResponse().equals("N/A") ? "" : s.getResponse());
        inquiryStatusComboBox.setValue(s.getInquiryStatus());
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.CUSTOMER_INQUIRIES_FILE, inquiryList);
        inquiryTableView.getItems().setAll(inquiryList);
        inquiryTableView.refresh();
    }

    private void clearFields() {
        inquiryIdTextField.clear();
        customerIdTextField.clear();
        customerNameTextField.clear();
        contactInfoTextField.clear();
        questionTextField.clear();
        responseTextField.clear();
        propertyIdComboBox.setValue(null);
        inquiryStatusComboBox.setValue(null);
    }
}
