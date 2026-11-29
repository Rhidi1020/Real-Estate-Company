package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.FileManager;
import com.example.realestatecompany.legalOfficer.OwnershipRecord;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-1: Verify property ownership records and generate title clearance status. */
public class TitleVerificationViewController
{
    @javafx.fxml.FXML
    private TextField recordIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private TextField ownerNameTextField;
    @javafx.fxml.FXML
    private TextField deedNumberTextField;
    @javafx.fxml.FXML
    private TextField mutationNumberTextField;
    @javafx.fxml.FXML
    private ComboBox<String> titleStatusComboBox;
    @javafx.fxml.FXML
    private TextArea clearanceTextArea;
    @javafx.fxml.FXML
    private TableView<OwnershipRecord> ownershipTableView;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> recordIdCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> ownerNameCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> deedNumberCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> mutationNumberCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, LocalDate> verificationDateCol;
    @javafx.fxml.FXML
    private TableColumn<OwnershipRecord, String> titleStatusCol;

    private ArrayList<OwnershipRecord> recordList;

    @javafx.fxml.FXML
    public void initialize() {
        recordIdCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        ownerNameCol.setCellValueFactory(new PropertyValueFactory<>("ownerName"));
        deedNumberCol.setCellValueFactory(new PropertyValueFactory<>("deedNumber"));
        mutationNumberCol.setCellValueFactory(new PropertyValueFactory<>("mutationNumber"));
        verificationDateCol.setCellValueFactory(new PropertyValueFactory<>("verificationDate"));
        titleStatusCol.setCellValueFactory(new PropertyValueFactory<>("titleStatus"));

        titleStatusComboBox.getItems().addAll("Clear", "Defective", "Under Review");
        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());
        clearanceTextArea.setEditable(false);

        recordList = FileManager.loadList(FileManager.OWNERSHIP_RECORDS_FILE);
        ownershipTableView.getItems().setAll(recordList);
    }

    @javafx.fxml.FXML
    public void handleAddRecordButton() {
        String id = recordIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(ownerNameTextField.getText())
                || ViewUtil.isEmpty(deedNumberTextField.getText()) || ViewUtil.isEmpty(mutationNumberTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Record ID, Owner Name, Deed No. and Mutation (Khatian) No. are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null) {
            ViewUtil.showError("No Property", "Please select a property (properties are listed by the Sales Executive).");
            return;
        }
        for (OwnershipRecord r : recordList) {
            if (r.getRecordId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "An ownership record with ID " + id + " already exists.");
                return;
            }
            if (r.getDeedNumber().equalsIgnoreCase(deedNumberTextField.getText().trim())) {
                ViewUtil.showError("Duplicate Deed", "Deed number " + r.getDeedNumber() + " is already recorded for property " + r.getPropertyId() + ".");
                return;
            }
        }
        recordList.add(new OwnershipRecord(id, propertyIdComboBox.getValue(), ownerNameTextField.getText().trim(),
                deedNumberTextField.getText().trim(), mutationNumberTextField.getText().trim(), null, "Pending"));
        saveAndRefresh();
        recordIdTextField.clear();
        ownerNameTextField.clear();
        deedNumberTextField.clear();
        mutationNumberTextField.clear();
        propertyIdComboBox.setValue(null);
        ViewUtil.showInfo("Record Added", "Ownership record " + id + " added with status Pending.");
    }

    @javafx.fxml.FXML
    public void handleGenerateTitleStatusButton() {
        OwnershipRecord r = ownershipTableView.getSelectionModel().getSelectedItem();
        if (r == null) {
            ViewUtil.showWarning("No Selection", "Please select an ownership record to verify.");
            return;
        }
        if (titleStatusComboBox.getValue() == null) {
            ViewUtil.showError("No Status", "Please select the verified title status.");
            return;
        }
        r.setTitleStatus(titleStatusComboBox.getValue());
        r.setVerificationDate(LocalDate.now());
        saveAndRefresh();

        String note;
        switch (r.getTitleStatus()) {
            case "Clear": note = "The title is free of defects and the property may be sold or registered."; break;
            case "Defective": note = "Title defects found. Sale and registration must be put on hold."; break;
            default: note = "Further documents are required before a decision can be made."; break;
        }
        String text = "TITLE CLEARANCE STATUS\n"
                + "Record ID       : " + r.getRecordId() + "\n"
                + "Property ID     : " + r.getPropertyId() + "\n"
                + "Owner           : " + r.getOwnerName() + "\n"
                + "Deed No.        : " + r.getDeedNumber() + "\n"
                + "Mutation No.    : " + r.getMutationNumber() + "\n"
                + "Verified On     : " + r.getVerificationDate() + "\n"
                + "Status          : " + r.getTitleStatus().toUpperCase() + "\n"
                + note + "\n";
        clearanceTextArea.setText(text);
        ViewUtil.writeTextFile("TitleClearance_" + r.getRecordId() + ".txt", text);
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        OwnershipRecord r = ownershipTableView.getSelectionModel().getSelectedItem();
        if (r == null) {
            ViewUtil.showWarning("No Selection", "Please select a record to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Record", "Delete ownership record " + r.getRecordId() + "?")) {
            recordList.remove(r);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.OWNERSHIP_RECORDS_FILE, recordList);
        ownershipTableView.getItems().setAll(recordList);
        ownershipTableView.refresh();
    }
}
