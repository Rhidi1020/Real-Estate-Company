package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.FileManager;
import com.example.realestatecompany.legalOfficer.LegalAgreement;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-2: Draft and generate purchase agreements and lease agreements for properties. */
public class AgreementViewController
{
    @javafx.fxml.FXML
    private TextField agreementIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> agreementTypeComboBox;
    @javafx.fxml.FXML
    private TextField partyNameTextField;
    @javafx.fxml.FXML
    private TextField agreementAmountTextField;
    @javafx.fxml.FXML
    private TextField leaseDurationTextField;
    @javafx.fxml.FXML
    private DatePicker agreementDatePicker;
    @javafx.fxml.FXML
    private TextArea agreementTextArea;
    @javafx.fxml.FXML
    private TableView<LegalAgreement> agreementTableView;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, String> agreementIdCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, String> agreementTypeCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, String> partyNameCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, Double> agreementAmountCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, Integer> leaseDurationMonthsCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, LocalDate> agreementDateCol;
    @javafx.fxml.FXML
    private TableColumn<LegalAgreement, String> agreementStatusCol;

    private ArrayList<LegalAgreement> agreementList;

    @javafx.fxml.FXML
    public void initialize() {
        agreementIdCol.setCellValueFactory(new PropertyValueFactory<>("agreementId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        agreementTypeCol.setCellValueFactory(new PropertyValueFactory<>("agreementType"));
        partyNameCol.setCellValueFactory(new PropertyValueFactory<>("partyName"));
        agreementAmountCol.setCellValueFactory(new PropertyValueFactory<>("agreementAmount"));
        leaseDurationMonthsCol.setCellValueFactory(new PropertyValueFactory<>("leaseDurationMonths"));
        agreementDateCol.setCellValueFactory(new PropertyValueFactory<>("agreementDate"));
        agreementStatusCol.setCellValueFactory(new PropertyValueFactory<>("agreementStatus"));

        agreementTypeComboBox.getItems().addAll("Purchase Agreement", "Lease Agreement");
        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());
        agreementTextArea.setEditable(false);

        agreementList = FileManager.loadList(FileManager.LEGAL_AGREEMENTS_FILE);
        agreementTableView.getItems().setAll(agreementList);
    }

    @javafx.fxml.FXML
    public void handleDraftAgreementButton() {
        String id = agreementIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(partyNameTextField.getText()) || ViewUtil.isEmpty(agreementAmountTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Agreement ID, Party Name and Amount are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || agreementTypeComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select the property and the agreement type.");
            return;
        }
        if (agreementDatePicker.getValue() == null) {
            ViewUtil.showError("Missing Date", "Please pick the agreement date.");
            return;
        }
        for (LegalAgreement a : agreementList) {
            if (a.getAgreementId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "An agreement with ID " + id + " already exists.");
                return;
            }
        }
        double amount;
        int months = 0;
        try {
            amount = Double.parseDouble(agreementAmountTextField.getText().trim());
            if (agreementTypeComboBox.getValue().equals("Lease Agreement")) {
                if (ViewUtil.isEmpty(leaseDurationTextField.getText())) {
                    ViewUtil.showError("Missing Duration", "A lease agreement needs a lease duration in months.");
                    return;
                }
                months = Integer.parseInt(leaseDurationTextField.getText().trim());
            }
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Number", "Amount must be a number and lease duration must be a whole number of months.");
            return;
        }
        if (amount <= 0) {
            ViewUtil.showError("Invalid Amount", "Amount must be greater than 0.");
            return;
        }
        if (agreementTypeComboBox.getValue().equals("Lease Agreement") && (months < 1 || months > 120)) {
            ViewUtil.showError("Invalid Duration", "Lease duration must be between 1 and 120 months.");
            return;
        }
        agreementList.add(new LegalAgreement(id, propertyIdComboBox.getValue(), agreementTypeComboBox.getValue(),
                partyNameTextField.getText().trim(), amount, months, agreementDatePicker.getValue(), "Draft"));
        saveAndRefresh();
        agreementIdTextField.clear();
        partyNameTextField.clear();
        agreementAmountTextField.clear();
        leaseDurationTextField.clear();
        agreementDatePicker.setValue(null);
        ViewUtil.showInfo("Draft Saved", "Agreement " + id + " saved as Draft.");
    }

    @javafx.fxml.FXML
    public void handleGenerateDocumentButton() {
        LegalAgreement a = agreementTableView.getSelectionModel().getSelectedItem();
        if (a == null) {
            ViewUtil.showWarning("No Selection", "Please select an agreement to generate.");
            return;
        }
        boolean lease = a.getAgreementType().equals("Lease Agreement");
        String body = "=============================================\n"
                + "   EAST WEST PROPERTIES, BASHUNDHARA\n"
                + "   " + a.getAgreementType().toUpperCase() + "\n"
                + "=============================================\n"
                + "Agreement No. : " + a.getAgreementId() + "\n"
                + "Date          : " + a.getAgreementDate() + "\n\n"
                + "This agreement is made between East West Properties (the "
                + (lease ? "Lessor" : "Seller") + ") and " + a.getPartyName() + " (the " + (lease ? "Lessee" : "Purchaser") + ")\n"
                + "for the property identified as " + a.getPropertyId() + ".\n\n"
                + (lease
                ? String.format("1. Monthly rent: %,.2f BDT%n2. Lease term: %d months from the agreement date.%n", a.getAgreementAmount(), a.getLeaseDurationMonths())
                : String.format("1. Total purchase price: %,.2f BDT%n2. Ownership transfers on full payment and registration.%n", a.getAgreementAmount()))
                + "3. Both parties agree to the company's standard terms and conditions.\n\n"
                + "____________________          ____________________\n"
                + "East West Properties          " + a.getPartyName() + "\n";
        agreementTextArea.setText(body);
        if (ViewUtil.writeTextFile("Agreement_" + a.getAgreementId() + ".txt", body)) {
            if (a.getAgreementStatus().equals("Draft")) a.setAgreementStatus("Generated");
            saveAndRefresh();
            ViewUtil.showInfo("Document Generated", "Saved as Agreement_" + a.getAgreementId() + ".txt");
        }
    }

    @javafx.fxml.FXML
    public void handleMarkSignedButton() {
        LegalAgreement a = agreementTableView.getSelectionModel().getSelectedItem();
        if (a == null) {
            ViewUtil.showWarning("No Selection", "Please select an agreement.");
            return;
        }
        if (a.getAgreementStatus().equals("Draft")) {
            ViewUtil.showError("Not Generated", "Generate the agreement document before marking it as signed.");
            return;
        }
        a.setAgreementStatus("Signed");
        saveAndRefresh();
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        LegalAgreement a = agreementTableView.getSelectionModel().getSelectedItem();
        if (a == null) {
            ViewUtil.showWarning("No Selection", "Please select an agreement to delete.");
            return;
        }
        if (a.getAgreementStatus().equals("Signed")) {
            ViewUtil.showError("Cannot Delete", "A signed agreement cannot be deleted.");
            return;
        }
        if (ViewUtil.confirm("Delete Agreement", "Delete agreement " + a.getAgreementId() + "?")) {
            agreementList.remove(a);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.LEGAL_AGREEMENTS_FILE, agreementList);
        agreementTableView.getItems().setAll(agreementList);
        agreementTableView.refresh();
    }
}
