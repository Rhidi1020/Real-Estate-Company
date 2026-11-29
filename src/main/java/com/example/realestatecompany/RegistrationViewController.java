package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.FileManager;
import com.example.realestatecompany.legalOfficer.RegistrationDocument;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-4: Prepare and manage property registration documentation and status. */
public class RegistrationViewController
{
    @javafx.fxml.FXML
    private TextField registrationIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private TextField buyerNameTextField;
    @javafx.fxml.FXML
    private TextField subRegistryOfficeTextField;
    @javafx.fxml.FXML
    private TextField deedValueTextField;
    @javafx.fxml.FXML
    private TextField registrationFeeTextField;
    @javafx.fxml.FXML
    private DatePicker submissionDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> registrationStatusComboBox;
    @javafx.fxml.FXML
    private TableView<RegistrationDocument> registrationTableView;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, String> registrationIdCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, String> buyerNameCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, String> subRegistryOfficeCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, Double> deedValueCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, Double> registrationFeeCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, LocalDate> submissionDateCol;
    @javafx.fxml.FXML
    private TableColumn<RegistrationDocument, String> registrationStatusCol;

    private ArrayList<RegistrationDocument> registrationList;

    @javafx.fxml.FXML
    public void initialize() {
        registrationIdCol.setCellValueFactory(new PropertyValueFactory<>("registrationId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        buyerNameCol.setCellValueFactory(new PropertyValueFactory<>("buyerName"));
        subRegistryOfficeCol.setCellValueFactory(new PropertyValueFactory<>("subRegistryOffice"));
        deedValueCol.setCellValueFactory(new PropertyValueFactory<>("deedValue"));
        registrationFeeCol.setCellValueFactory(new PropertyValueFactory<>("registrationFee"));
        submissionDateCol.setCellValueFactory(new PropertyValueFactory<>("submissionDate"));
        registrationStatusCol.setCellValueFactory(new PropertyValueFactory<>("registrationStatus"));

        registrationStatusComboBox.getItems().addAll("Documents Pending", "Submitted", "Under Process", "Registered", "Rejected");
        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());

        registrationList = FileManager.loadList(FileManager.REGISTRATION_DOCUMENTS_FILE);
        registrationTableView.getItems().setAll(registrationList);
    }

    @javafx.fxml.FXML
    public void handlePrepareButton() {
        String id = registrationIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(buyerNameTextField.getText()) || ViewUtil.isEmpty(subRegistryOfficeTextField.getText())
                || ViewUtil.isEmpty(deedValueTextField.getText()) || ViewUtil.isEmpty(registrationFeeTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Registration ID, Buyer, Sub-Registry Office, Deed Value and Fee are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null) {
            ViewUtil.showError("No Property", "Please select a property.");
            return;
        }
        if (submissionDatePicker.getValue() == null) {
            ViewUtil.showError("Missing Date", "Please pick the submission date.");
            return;
        }
        for (RegistrationDocument r : registrationList) {
            if (r.getRegistrationId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A registration with ID " + id + " already exists.");
                return;
            }
            if (r.getPropertyId().equals(propertyIdComboBox.getValue()) && !r.getRegistrationStatus().equals("Rejected")) {
                ViewUtil.showError("Already In Progress", "Property " + r.getPropertyId() + " already has an active registration (" + r.getRegistrationId() + ").");
                return;
            }
        }
        double deedValue, fee;
        try {
            deedValue = Double.parseDouble(deedValueTextField.getText().trim());
            fee = Double.parseDouble(registrationFeeTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Number", "Deed value and registration fee must be numbers.");
            return;
        }
        if (deedValue <= 0 || fee < 0) {
            ViewUtil.showError("Invalid Number", "Deed value must be greater than 0 and the fee cannot be negative.");
            return;
        }
        if (fee >= deedValue) {
            ViewUtil.showError("Invalid Fee", "Registration fee cannot be equal to or more than the deed value.");
            return;
        }
        String status = registrationStatusComboBox.getValue() == null ? "Documents Pending" : registrationStatusComboBox.getValue();
        registrationList.add(new RegistrationDocument(id, propertyIdComboBox.getValue(), buyerNameTextField.getText().trim(),
                subRegistryOfficeTextField.getText().trim(), deedValue, fee, submissionDatePicker.getValue(), status));
        saveAndRefresh();
        registrationIdTextField.clear();
        buyerNameTextField.clear();
        subRegistryOfficeTextField.clear();
        deedValueTextField.clear();
        registrationFeeTextField.clear();
        submissionDatePicker.setValue(null);
        propertyIdComboBox.setValue(null);
        registrationStatusComboBox.setValue(null);
        ViewUtil.showInfo("Documentation Prepared", "Registration file " + id + " created with status \"" + status + "\".");
    }

    @javafx.fxml.FXML
    public void handleUpdateStatusButton() {
        RegistrationDocument r = registrationTableView.getSelectionModel().getSelectedItem();
        if (r == null) {
            ViewUtil.showWarning("No Selection", "Please select a registration from the table.");
            return;
        }
        if (registrationStatusComboBox.getValue() == null) {
            ViewUtil.showError("No Status", "Please select the new registration status.");
            return;
        }
        if (r.getRegistrationStatus().equals("Registered")) {
            ViewUtil.showError("Already Registered", "This property is already registered; the status cannot be changed.");
            return;
        }
        r.setRegistrationStatus(registrationStatusComboBox.getValue());
        saveAndRefresh();
        ViewUtil.showInfo("Status Updated", "Registration " + r.getRegistrationId() + " is now \"" + r.getRegistrationStatus() + "\".");
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        RegistrationDocument r = registrationTableView.getSelectionModel().getSelectedItem();
        if (r == null) {
            ViewUtil.showWarning("No Selection", "Please select a registration to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Registration", "Delete registration " + r.getRegistrationId() + "?")) {
            registrationList.remove(r);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.REGISTRATION_DOCUMENTS_FILE, registrationList);
        registrationTableView.getItems().setAll(registrationList);
        registrationTableView.refresh();
    }
}
