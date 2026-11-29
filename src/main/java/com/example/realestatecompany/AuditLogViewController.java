package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.*;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-7: Maintain legal audit logs and compliance reports for company properties. */
public class AuditLogViewController
{
    @javafx.fxml.FXML
    private TextField logIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private DatePicker auditDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> auditAreaComboBox;
    @javafx.fxml.FXML
    private TextField auditorNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> complianceStatusComboBox;
    @javafx.fxml.FXML
    private TextField findingsTextField;
    @javafx.fxml.FXML
    private TextArea reportTextArea;
    @javafx.fxml.FXML
    private TableView<AuditLog> auditLogTableView;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> logIdCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, LocalDate> auditDateCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> auditAreaCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> auditorNameCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> complianceStatusCol;
    @javafx.fxml.FXML
    private TableColumn<AuditLog, String> findingsCol;

    private ArrayList<AuditLog> logList;

    @javafx.fxml.FXML
    public void initialize() {
        logIdCol.setCellValueFactory(new PropertyValueFactory<>("logId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        auditDateCol.setCellValueFactory(new PropertyValueFactory<>("auditDate"));
        auditAreaCol.setCellValueFactory(new PropertyValueFactory<>("auditArea"));
        auditorNameCol.setCellValueFactory(new PropertyValueFactory<>("auditorName"));
        complianceStatusCol.setCellValueFactory(new PropertyValueFactory<>("complianceStatus"));
        findingsCol.setCellValueFactory(new PropertyValueFactory<>("findings"));

        auditAreaComboBox.getItems().addAll("Title & Ownership", "Agreements", "Regulatory Compliance",
                "Registration", "KYC Records", "Disputes & Encumbrances");
        complianceStatusComboBox.getItems().addAll("Compliant", "Partially Compliant", "Non-Compliant");
        propertyIdComboBox.getItems().addAll(FileManager.loadPropertyIds());
        reportTextArea.setEditable(false);

        logList = FileManager.loadList(FileManager.AUDIT_LOGS_FILE);
        auditLogTableView.getItems().setAll(logList);
    }

    @javafx.fxml.FXML
    public void handleAddLogButton() {
        String id = logIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(auditorNameTextField.getText()) || ViewUtil.isEmpty(findingsTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Log ID, Auditor Name and Findings are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || auditAreaComboBox.getValue() == null || complianceStatusComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select the property, audit area and compliance status.");
            return;
        }
        if (auditDatePicker.getValue() == null || auditDatePicker.getValue().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "Please pick an audit date that is today or earlier.");
            return;
        }
        for (AuditLog l : logList) {
            if (l.getLogId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "An audit log with ID " + id + " already exists.");
                return;
            }
        }
        logList.add(new AuditLog(id, propertyIdComboBox.getValue(), auditDatePicker.getValue(), auditAreaComboBox.getValue(),
                auditorNameTextField.getText().trim(), complianceStatusComboBox.getValue(), findingsTextField.getText().trim()));
        saveAndRefresh();
        logIdTextField.clear();
        findingsTextField.clear();
        auditAreaComboBox.setValue(null);
        complianceStatusComboBox.setValue(null);
        ViewUtil.showInfo("Log Added", "Audit log " + id + " recorded.");
    }

    /** Builds a compliance report from the audit logs plus the status of the other legal records. */
    @javafx.fxml.FXML
    public void handleGenerateReportButton() {
        if (logList.isEmpty()) {
            ViewUtil.showWarning("No Data", "Add at least one audit log before generating a report.");
            return;
        }
        int compliant = 0, partial = 0, non = 0;
        StringBuilder issues = new StringBuilder();
        for (AuditLog l : logList) {
            switch (l.getComplianceStatus()) {
                case "Compliant": compliant++; break;
                case "Partially Compliant": partial++; break;
                default: non++; break;
            }
            if (!l.getComplianceStatus().equals("Compliant")) {
                issues.append("  - ").append(l.getPropertyId()).append(" [").append(l.getAuditArea()).append("] ")
                        .append(l.getComplianceStatus()).append(": ").append(l.getFindings()).append("\n");
            }
        }
        ArrayList<OwnershipRecord> titles = FileManager.loadList(FileManager.OWNERSHIP_RECORDS_FILE);
        ArrayList<ComplianceChecklist> checklists = FileManager.loadList(FileManager.COMPLIANCE_CHECKLISTS_FILE);
        ArrayList<LegalCase> cases = FileManager.loadList(FileManager.LEGAL_CASES_FILE);
        int clearTitles = 0, certificates = 0, openCases = 0;
        for (OwnershipRecord r : titles) if (r.getTitleStatus().equals("Clear")) clearTitles++;
        for (ComplianceChecklist c : checklists) if (c.getCertificateStatus().equals("Issued")) certificates++;
        for (LegalCase c : cases) if (c.getCaseStatus().equals("Open") || c.getCaseStatus().equals("In Progress")) openCases++;

        String report = "LEGAL COMPLIANCE REPORT - East West Properties\n"
                + "Generated on: " + LocalDate.now() + "\n\n"
                + "Audit logs: " + logList.size() + "  (Compliant " + compliant + ", Partial " + partial + ", Non-compliant " + non + ")\n"
                + String.format("Compliance rate: %.1f%%%n", compliant * 100.0 / logList.size())
                + "Clear titles: " + clearTitles + " of " + titles.size() + " ownership records\n"
                + "Clearance certificates issued: " + certificates + " of " + checklists.size() + " checklists\n"
                + "Unresolved legal cases: " + openCases + "\n\n"
                + "Items needing action:\n" + (issues.length() == 0 ? "  None\n" : issues.toString());
        reportTextArea.setText(report);
        String fileName = "ComplianceReport_" + LocalDate.now() + ".txt";
        if (ViewUtil.writeTextFile(fileName, report)) {
            ViewUtil.showInfo("Report Generated", "Compliance report saved as " + fileName);
        }
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        AuditLog l = auditLogTableView.getSelectionModel().getSelectedItem();
        if (l == null) {
            ViewUtil.showWarning("No Selection", "Please select an audit log to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Log", "Delete audit log " + l.getLogId() + "?")) {
            logList.remove(l);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.AUDIT_LOGS_FILE, logList);
        auditLogTableView.getItems().setAll(logList);
        auditLogTableView.refresh();
    }
}
