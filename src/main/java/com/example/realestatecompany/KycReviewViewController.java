package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.FileManager;
import com.example.realestatecompany.legalOfficer.KycDocument;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-5: Review and approve customer-submitted legal and KYC documents. */
public class KycReviewViewController
{
    @javafx.fxml.FXML
    private TextField documentIdTextField;
    @javafx.fxml.FXML
    private TextField customerNameTextField;
    @javafx.fxml.FXML
    private TextField customerPhoneTextField;
    @javafx.fxml.FXML
    private ComboBox<String> documentTypeComboBox;
    @javafx.fxml.FXML
    private TextField documentNumberTextField;
    @javafx.fxml.FXML
    private DatePicker submissionDatePicker;
    @javafx.fxml.FXML
    private TextField remarksTextField;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TableView<KycDocument> kycTableView;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> documentIdCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> customerNameCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> customerPhoneCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> documentTypeCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> documentNumberCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, LocalDate> submissionDateCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> reviewStatusCol;
    @javafx.fxml.FXML
    private TableColumn<KycDocument, String> remarksCol;

    private ArrayList<KycDocument> kycList;

    @javafx.fxml.FXML
    public void initialize() {
        documentIdCol.setCellValueFactory(new PropertyValueFactory<>("documentId"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerPhoneCol.setCellValueFactory(new PropertyValueFactory<>("customerPhone"));
        documentTypeCol.setCellValueFactory(new PropertyValueFactory<>("documentType"));
        documentNumberCol.setCellValueFactory(new PropertyValueFactory<>("documentNumber"));
        submissionDateCol.setCellValueFactory(new PropertyValueFactory<>("submissionDate"));
        reviewStatusCol.setCellValueFactory(new PropertyValueFactory<>("reviewStatus"));
        remarksCol.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        documentTypeComboBox.getItems().addAll("National ID (NID)", "Passport", "TIN Certificate", "Bank Statement",
                "Utility Bill", "Power of Attorney", "Trade License");
        filterStatusComboBox.getItems().addAll("All", "Pending", "Approved", "Rejected");

        kycList = FileManager.loadList(FileManager.KYC_DOCUMENTS_FILE);
        kycTableView.getItems().setAll(kycList);
    }

    @javafx.fxml.FXML
    public void handleLogSubmissionButton() {
        String id = documentIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(customerNameTextField.getText())
                || ViewUtil.isEmpty(customerPhoneTextField.getText()) || ViewUtil.isEmpty(documentNumberTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Document ID, Customer Name, Phone and Document Number are required.");
            return;
        }
        if (!ViewUtil.isValidPhone(customerPhoneTextField.getText())) {
            ViewUtil.showError("Invalid Phone", "Phone must be 11 digits and start with 01.");
            return;
        }
        if (documentTypeComboBox.getValue() == null) {
            ViewUtil.showError("No Document Type", "Please select the document type.");
            return;
        }
        if (submissionDatePicker.getValue() == null || submissionDatePicker.getValue().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "Please pick a submission date that is today or earlier.");
            return;
        }
        if (documentTypeComboBox.getValue().equals("National ID (NID)")
                && !documentNumberTextField.getText().trim().matches("\\d{10}|\\d{13}|\\d{17}")) {
            ViewUtil.showError("Invalid NID", "An NID number must contain 10, 13 or 17 digits.");
            return;
        }
        for (KycDocument d : kycList) {
            if (d.getDocumentId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A document with ID " + id + " already exists.");
                return;
            }
        }
        String remarks = ViewUtil.isEmpty(remarksTextField.getText()) ? "N/A" : remarksTextField.getText().trim();
        kycList.add(new KycDocument(id, customerNameTextField.getText().trim(), customerPhoneTextField.getText().trim(),
                documentTypeComboBox.getValue(), documentNumberTextField.getText().trim(), submissionDatePicker.getValue(),
                "Pending", remarks));
        saveAndRefresh();
        documentIdTextField.clear();
        customerNameTextField.clear();
        customerPhoneTextField.clear();
        documentNumberTextField.clear();
        remarksTextField.clear();
        documentTypeComboBox.setValue(null);
        submissionDatePicker.setValue(null);
        ViewUtil.showInfo("Submission Logged", "Document " + id + " is pending review.");
    }

    @javafx.fxml.FXML
    public void handleApproveButton() {
        KycDocument d = getPendingSelection();
        if (d == null) return;
        d.setReviewStatus("Approved");
        d.setRemarks(ViewUtil.isEmpty(remarksTextField.getText()) ? "Verified" : remarksTextField.getText().trim());
        saveAndRefresh();
        remarksTextField.clear();
        ViewUtil.showInfo("Approved", "Document " + d.getDocumentId() + " approved.");
    }

    @javafx.fxml.FXML
    public void handleRejectButton() {
        KycDocument d = getPendingSelection();
        if (d == null) return;
        if (ViewUtil.isEmpty(remarksTextField.getText())) {
            ViewUtil.showError("Reason Required", "Please enter the reason for rejection in Remarks.");
            return;
        }
        d.setReviewStatus("Rejected");
        d.setRemarks(remarksTextField.getText().trim());
        saveAndRefresh();
        remarksTextField.clear();
        ViewUtil.showInfo("Rejected", "Document " + d.getDocumentId() + " rejected.");
    }

    @javafx.fxml.FXML
    public void handleFilterButton() {
        String status = filterStatusComboBox.getValue();
        if (status == null) {
            ViewUtil.showWarning("No Filter", "Please choose a status to filter by.");
            return;
        }
        ArrayList<KycDocument> filtered = new ArrayList<>();
        for (KycDocument d : kycList) {
            if (status.equals("All") || d.getReviewStatus().equals(status)) filtered.add(d);
        }
        kycTableView.getItems().setAll(filtered);
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        KycDocument d = kycTableView.getSelectionModel().getSelectedItem();
        if (d == null) {
            ViewUtil.showWarning("No Selection", "Please select a document to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Document", "Delete document " + d.getDocumentId() + "?")) {
            kycList.remove(d);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private KycDocument getPendingSelection() {
        KycDocument d = kycTableView.getSelectionModel().getSelectedItem();
        if (d == null) {
            ViewUtil.showWarning("No Selection", "Please select a document from the table.");
            return null;
        }
        if (!d.getReviewStatus().equals("Pending")) {
            ViewUtil.showWarning("Already Reviewed", "This document has already been " + d.getReviewStatus().toLowerCase() + ".");
            return null;
        }
        return d;
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.KYC_DOCUMENTS_FILE, kycList);
        kycTableView.getItems().setAll(kycList);
        kycTableView.refresh();
    }
}
