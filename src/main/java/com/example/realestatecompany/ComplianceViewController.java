package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.ComplianceChecklist;
import com.example.realestatecompany.legalOfficer.FileManager;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-3: Verify regulatory compliance checklist and issue legal clearance certificates. */
public class ComplianceViewController
{
    @javafx.fxml.FXML
    private TextField checklistIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private DatePicker checkDatePicker;
    @javafx.fxml.FXML
    private CheckBox rajukApprovedCheckBox;
    @javafx.fxml.FXML
    private CheckBox environmentalClearedCheckBox;
    @javafx.fxml.FXML
    private CheckBox fireSafetyClearedCheckBox;
    @javafx.fxml.FXML
    private CheckBox utilityApprovedCheckBox;
    @javafx.fxml.FXML
    private CheckBox taxClearedCheckBox;
    @javafx.fxml.FXML
    private TextArea certificateTextArea;
    @javafx.fxml.FXML
    private TableView<ComplianceChecklist> complianceTableView;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, String> checklistIdCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, LocalDate> checkDateCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, Boolean> rajukApprovedCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, Boolean> environmentalClearedCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, Boolean> fireSafetyClearedCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, Boolean> utilityApprovedCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, Boolean> taxClearedCol;
    @javafx.fxml.FXML
    private TableColumn<ComplianceChecklist, String> certificateStatusCol;

    private ArrayList<ComplianceChecklist> checklistList;

    @javafx.fxml.FXML
    public void initialize() {
        checklistIdCol.setCellValueFactory(new PropertyValueFactory<>("checklistId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        checkDateCol.setCellValueFactory(new PropertyValueFactory<>("checkDate"));
        rajukApprovedCol.setCellValueFactory(new PropertyValueFactory<>("rajukApproved"));
        environmentalClearedCol.setCellValueFactory(new PropertyValueFactory<>("environmentalCleared"));
        fireSafetyClearedCol.setCellValueFactory(new PropertyValueFactory<>("fireSafetyCleared"));
        utilityApprovedCol.setCellValueFactory(new PropertyValueFactory<>("utilityApproved"));
        taxClearedCol.setCellValueFactory(new PropertyValueFactory<>("taxCleared"));
        certificateStatusCol.setCellValueFactory(new PropertyValueFactory<>("certificateStatus"));

        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());
        certificateTextArea.setEditable(false);

        checklistList = FileManager.loadList(FileManager.COMPLIANCE_CHECKLISTS_FILE);
        complianceTableView.getItems().setAll(checklistList);
    }

    @javafx.fxml.FXML
    public void handleSaveChecklistButton() {
        String id = checklistIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id)) {
            ViewUtil.showError("Missing Field", "Checklist ID cannot be empty.");
            return;
        }
        if (propertyIdComboBox.getValue() == null) {
            ViewUtil.showError("No Property", "Please select a property.");
            return;
        }
        if (checkDatePicker.getValue() == null) {
            ViewUtil.showError("Missing Date", "Please pick the inspection/check date.");
            return;
        }
        if (checkDatePicker.getValue().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "The check date cannot be in the future.");
            return;
        }
        for (ComplianceChecklist c : checklistList) {
            if (c.getChecklistId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A checklist with ID " + id + " already exists.");
                return;
            }
        }
        checklistList.add(new ComplianceChecklist(id, propertyIdComboBox.getValue(), checkDatePicker.getValue(),
                rajukApprovedCheckBox.isSelected(), environmentalClearedCheckBox.isSelected(), fireSafetyClearedCheckBox.isSelected(),
                utilityApprovedCheckBox.isSelected(), taxClearedCheckBox.isSelected(), "Pending"));
        saveAndRefresh();
        ViewUtil.showInfo("Checklist Saved", "Compliance checklist " + id + " saved.");
        clearFields();
    }

    /** Re-applies the ticked boxes to the selected checklist (e.g. after a missing approval arrives). */
    @javafx.fxml.FXML
    public void handleUpdateChecklistButton() {
        ComplianceChecklist c = complianceTableView.getSelectionModel().getSelectedItem();
        if (c == null) {
            ViewUtil.showWarning("No Selection", "Please select a checklist from the table.");
            return;
        }
        if (c.getCertificateStatus().equals("Issued")) {
            ViewUtil.showError("Already Issued", "A certificate has already been issued for this checklist.");
            return;
        }
        c.setRajukApproved(rajukApprovedCheckBox.isSelected());
        c.setEnvironmentalCleared(environmentalClearedCheckBox.isSelected());
        c.setFireSafetyCleared(fireSafetyClearedCheckBox.isSelected());
        c.setUtilityApproved(utilityApprovedCheckBox.isSelected());
        c.setTaxCleared(taxClearedCheckBox.isSelected());
        if (checkDatePicker.getValue() != null) c.setCheckDate(checkDatePicker.getValue());
        saveAndRefresh();
        ViewUtil.showInfo("Checklist Updated", "Checklist " + c.getChecklistId() + " updated.");
    }

    @javafx.fxml.FXML
    public void handleIssueCertificateButton() {
        ComplianceChecklist c = complianceTableView.getSelectionModel().getSelectedItem();
        if (c == null) {
            ViewUtil.showWarning("No Selection", "Please select a checklist to issue its certificate.");
            return;
        }
        if (!c.allChecksPassed()) {
            StringBuilder missing = new StringBuilder("The following items are not yet verified:\n");
            if (!c.isRajukApproved()) missing.append("- RAJUK plan approval\n");
            if (!c.isEnvironmentalCleared()) missing.append("- Environmental clearance\n");
            if (!c.isFireSafetyCleared()) missing.append("- Fire safety certificate\n");
            if (!c.isUtilityApproved()) missing.append("- Utility connection approvals\n");
            if (!c.isTaxCleared()) missing.append("- Land development tax clearance\n");
            ViewUtil.showError("Cannot Issue Certificate", missing.toString());
            return;
        }
        c.setCertificateStatus("Issued");
        saveAndRefresh();
        String cert = "=============================================\n"
                + "   LEGAL CLEARANCE CERTIFICATE\n"
                + "   East West Properties, Bashundhara\n"
                + "=============================================\n"
                + "Certificate Ref : LCC-" + c.getChecklistId() + "\n"
                + "Property ID     : " + c.getPropertyId() + "\n"
                + "Inspection Date : " + c.getCheckDate() + "\n"
                + "Issued On       : " + LocalDate.now() + "\n\n"
                + "This certifies that the above property has satisfied all regulatory\n"
                + "requirements: RAJUK approval, environmental clearance, fire safety,\n"
                + "utility approvals and land development tax clearance.\n\n"
                + "Signed: ____________________  (Legal Officer)\n";
        certificateTextArea.setText(cert);
        ViewUtil.writeTextFile("ClearanceCertificate_" + c.getChecklistId() + ".txt", cert);
        ViewUtil.showInfo("Certificate Issued", "Legal clearance certificate issued for property " + c.getPropertyId() + ".");
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        ComplianceChecklist c = complianceTableView.getSelectionModel().getSelectedItem();
        if (c == null) {
            ViewUtil.showWarning("No Selection", "Please select a checklist to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Checklist", "Delete checklist " + c.getChecklistId() + "?")) {
            checklistList.remove(c);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleTableClick(MouseEvent event) {
        ComplianceChecklist c = complianceTableView.getSelectionModel().getSelectedItem();
        if (c == null) return;
        checklistIdTextField.setText(c.getChecklistId());
        propertyIdComboBox.setValue(c.getPropertyId());
        checkDatePicker.setValue(c.getCheckDate());
        rajukApprovedCheckBox.setSelected(c.isRajukApproved());
        environmentalClearedCheckBox.setSelected(c.isEnvironmentalCleared());
        fireSafetyClearedCheckBox.setSelected(c.isFireSafetyCleared());
        utilityApprovedCheckBox.setSelected(c.isUtilityApproved());
        taxClearedCheckBox.setSelected(c.isTaxCleared());
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private void clearFields() {
        checklistIdTextField.clear();
        propertyIdComboBox.setValue(null);
        checkDatePicker.setValue(null);
        rajukApprovedCheckBox.setSelected(false);
        environmentalClearedCheckBox.setSelected(false);
        fireSafetyClearedCheckBox.setSelected(false);
        utilityApprovedCheckBox.setSelected(false);
        taxClearedCheckBox.setSelected(false);
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.COMPLIANCE_CHECKLISTS_FILE, checklistList);
        complianceTableView.getItems().setAll(checklistList);
        complianceTableView.refresh();
    }
}
