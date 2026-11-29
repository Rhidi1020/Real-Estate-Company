package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.FileManager;
import com.example.realestatecompany.legalOfficer.LegalCase;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-6: Track and resolve property legal disputes, encumbrances, and NOC requests. */
public class LegalCaseViewController
{
    @javafx.fxml.FXML
    private TextField caseIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> caseTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private DatePicker filedDatePicker;
    @javafx.fxml.FXML
    private TextField descriptionTextField;
    @javafx.fxml.FXML
    private ComboBox<String> caseStatusComboBox;
    @javafx.fxml.FXML
    private TextField resolutionNoteTextField;
    @javafx.fxml.FXML
    private TableView<LegalCase> legalCaseTableView;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> caseIdCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> caseTypeCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> priorityCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, LocalDate> filedDateCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> descriptionCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> caseStatusCol;
    @javafx.fxml.FXML
    private TableColumn<LegalCase, String> resolutionNoteCol;

    private ArrayList<LegalCase> caseList;

    @javafx.fxml.FXML
    public void initialize() {
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        caseTypeCol.setCellValueFactory(new PropertyValueFactory<>("caseType"));
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        filedDateCol.setCellValueFactory(new PropertyValueFactory<>("filedDate"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        caseStatusCol.setCellValueFactory(new PropertyValueFactory<>("caseStatus"));
        resolutionNoteCol.setCellValueFactory(new PropertyValueFactory<>("resolutionNote"));

        caseTypeComboBox.getItems().addAll("Ownership Dispute", "Boundary Dispute", "Inheritance Claim",
                "Encumbrance / Mortgage", "NOC Request");
        priorityComboBox.getItems().addAll("Low", "Medium", "High");
        caseStatusComboBox.getItems().addAll("Open", "In Progress", "Resolved", "NOC Issued");
        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());

        caseList = FileManager.loadList(FileManager.LEGAL_CASES_FILE);
        legalCaseTableView.getItems().setAll(caseList);
    }

    @javafx.fxml.FXML
    public void handleLogCaseButton() {
        String id = caseIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(descriptionTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Case ID and Description are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || caseTypeComboBox.getValue() == null || priorityComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select the property, case type and priority.");
            return;
        }
        if (filedDatePicker.getValue() == null || filedDatePicker.getValue().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "Please pick a filing date that is today or earlier.");
            return;
        }
        for (LegalCase c : caseList) {
            if (c.getCaseId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A case with ID " + id + " already exists.");
                return;
            }
        }
        caseList.add(new LegalCase(id, propertyIdComboBox.getValue(), caseTypeComboBox.getValue(), priorityComboBox.getValue(),
                filedDatePicker.getValue(), descriptionTextField.getText().trim(), "Open", "N/A"));
        saveAndRefresh();
        caseIdTextField.clear();
        descriptionTextField.clear();
        propertyIdComboBox.setValue(null);
        caseTypeComboBox.setValue(null);
        priorityComboBox.setValue(null);
        filedDatePicker.setValue(null);
        ViewUtil.showInfo("Case Logged", "Case " + id + " opened.");
    }

    @javafx.fxml.FXML
    public void handleUpdateCaseButton() {
        LegalCase c = legalCaseTableView.getSelectionModel().getSelectedItem();
        if (c == null) {
            ViewUtil.showWarning("No Selection", "Please select a case from the table.");
            return;
        }
        String status = caseStatusComboBox.getValue();
        if (status == null) {
            ViewUtil.showError("No Status", "Please select the new case status.");
            return;
        }
        if (isClosed(c)) {
            ViewUtil.showError("Case Closed", "This case is already closed.");
            return;
        }
        if (status.equals("NOC Issued") && !c.getCaseType().equals("NOC Request")) {
            ViewUtil.showError("Invalid Status", "\"NOC Issued\" can only be used for NOC Request cases.");
            return;
        }
        boolean closing = status.equals("Resolved") || status.equals("NOC Issued");
        if (closing && ViewUtil.isEmpty(resolutionNoteTextField.getText())) {
            ViewUtil.showError("Resolution Required", "Please describe how the case was resolved before closing it.");
            return;
        }
        c.setCaseStatus(status);
        if (!ViewUtil.isEmpty(resolutionNoteTextField.getText())) c.setResolutionNote(resolutionNoteTextField.getText().trim());
        saveAndRefresh();
        resolutionNoteTextField.clear();
        caseStatusComboBox.setValue(null);
        ViewUtil.showInfo("Case Updated", "Case " + c.getCaseId() + " is now \"" + status + "\".");
    }

    @javafx.fxml.FXML
    public void handleShowOpenButton() {
        ArrayList<LegalCase> open = new ArrayList<>();
        for (LegalCase c : caseList) {
            if (!isClosed(c)) open.add(c);
        }
        legalCaseTableView.getItems().setAll(open);
        if (open.isEmpty()) ViewUtil.showInfo("No Open Cases", "All legal cases have been resolved.");
    }

    @javafx.fxml.FXML
    public void handleShowAllButton() {
        legalCaseTableView.getItems().setAll(caseList);
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        LegalCase c = legalCaseTableView.getSelectionModel().getSelectedItem();
        if (c == null) {
            ViewUtil.showWarning("No Selection", "Please select a case to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Case", "Delete case " + c.getCaseId() + "?")) {
            caseList.remove(c);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private boolean isClosed(LegalCase c) {
        return c.getCaseStatus().equals("Resolved") || c.getCaseStatus().equals("NOC Issued");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.LEGAL_CASES_FILE, caseList);
        legalCaseTableView.getItems().setAll(caseList);
        legalCaseTableView.refresh();
    }
}
