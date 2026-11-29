package com.example.realestatecompany;

import javafx.event.ActionEvent;

public class LegalOfficerViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void openTitleVerificationButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "title-verification-view.fxml", "Legal Goal 1 - Title Verification");
    }

    @javafx.fxml.FXML
    public void openAgreementsButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "agreement-view.fxml", "Legal Goal 2 - Purchase & Lease Agreements");
    }

    @javafx.fxml.FXML
    public void openComplianceButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "compliance-view.fxml", "Legal Goal 3 - Regulatory Compliance");
    }

    @javafx.fxml.FXML
    public void openRegistrationButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "registration-view.fxml", "Legal Goal 4 - Property Registration");
    }

    @javafx.fxml.FXML
    public void openKycReviewButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "kyc-review-view.fxml", "Legal Goal 5 - KYC Document Review");
    }

    @javafx.fxml.FXML
    public void openLegalCasesButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "legal-case-view.fxml", "Legal Goal 6 - Disputes, Encumbrances & NOC");
    }

    @javafx.fxml.FXML
    public void openAuditLogsButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "audit-log-view.fxml", "Legal Goal 7 - Audit Logs & Reports");
    }

    @javafx.fxml.FXML
    public void openHandoverClearanceButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "handover-clearance-view.fxml", "Legal Goal 8 - Handover & Final Clearance");
    }

    @javafx.fxml.FXML
    public void handleLogoutButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "hello-view.fxml", "East West Properties");
    }
}
