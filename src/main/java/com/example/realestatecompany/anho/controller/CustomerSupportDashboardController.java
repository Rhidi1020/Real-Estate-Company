package com.example.realestatecompany.anho.controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Alert;

import javafx.scene.control.Button;

public class CustomerSupportDashboardController {
    @javafx.fxml.FXML
    private Button pendingCasesButton;
    @javafx.fxml.FXML
    private Button registrationButton;
    @javafx.fxml.FXML
    private Button escalationButton;
    @javafx.fxml.FXML
    private Button reopenCaseButton;
    @javafx.fxml.FXML
    private Button priorityButton;
    @javafx.fxml.FXML
    private Button feedbackButton;
    @javafx.fxml.FXML
    private Button logoutButton;
    @javafx.fxml.FXML
    private Button serviceRecordButton;
    @javafx.fxml.FXML
    private Button caseClosureButton;

    @javafx.fxml.FXML
    public void openReopenCasePage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/reopen-case.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) reopenCaseButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Reopen Case");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Reopen Case");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void logout() {
    }


    @javafx.fxml.FXML
    public void openFeedbackPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/feedback-response.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) feedbackButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Feedback Response");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Feedback Response");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void openRegistrationPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/complaint-registration.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) registrationButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Complaint Registration");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Complaint Registration");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void openPriorityPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/complaint-priority.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) priorityButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Complaint Priority");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Complaint Priority");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }

    }

    @javafx.fxml.FXML
    public void openServiceRecordPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/service-record.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) serviceRecordButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Service Record Generator");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Service Record Generator");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void openEscalationPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/complaint-escalation.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) escalationButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Complaint Escalation");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Complaint Escalation");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void openCaseClosurePage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/case-closure.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) caseClosureButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Case Closure");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Case Closure");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @javafx.fxml.FXML
    public void openPendingCasesPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/pending-cases.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) pendingCasesButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Pending Cases");

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Navigation Error");
            alert.setHeaderText("Could Not Open Pending Cases");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
