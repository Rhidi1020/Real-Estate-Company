
package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.ComplaintData;
import com.example.realestatecompany.anho.model.Complaint;
import com.example.realestatecompany.anho.model.ComplaintRegistration;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class ComplaintRegistrationController {

    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;

    @javafx.fxml.FXML
    private TextArea complaintDetailsTextArea;

    @javafx.fxml.FXML
    private TextField complaintIdField;

    @javafx.fxml.FXML
    private TextField propertyIdField;

    @javafx.fxml.FXML
    private TextField clientIdField;

    @javafx.fxml.FXML
    private Button escalationPageButton;
    @javafx.fxml.FXML
    private Button priorityPageButton;

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll(
                "Property Issue",
                "Payment Issue",
                "Maintenance",
                "Documentation",
                "Other"
        );
    }

    @javafx.fxml.FXML
    public void clearButton() {
        complaintIdField.clear();
        clientIdField.clear();
        propertyIdField.clear();
        categoryComboBox.getSelectionModel().clearSelection();
        complaintDetailsTextArea.clear();
    }

    @javafx.fxml.FXML
    public void registerComplaintButton() {

        String clientIdText = clientIdField.getText();
        String propertyIdText = propertyIdField.getText();
        String category = categoryComboBox.getValue();
        String complaintDetails = complaintDetailsTextArea.getText();

        if (clientIdText.isEmpty() || propertyIdText.isEmpty()
                || category == null || complaintDetails.isEmpty()) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Missing Information");
            alert.setContentText("Please fill in all fields.");
            alert.showAndWait();
            return;
        }

        int clientId;
        int propertyId;

        try {
            clientId = Integer.parseInt(clientIdText);
            propertyId = Integer.parseInt(propertyIdText);

            if (clientId <= 0 || propertyId <= 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Input Error");
                alert.setHeaderText("Invalid ID");
                alert.setContentText("Client ID and Property ID must be positive numbers.");
                alert.showAndWait();
                return;
            }

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Invalid ID Format");
            alert.setContentText("Client ID and Property ID must contain numbers only.");
            alert.showAndWait();
            return;
        }

        int complaintId = 1001;

        for (Complaint complaint : ComplaintData.complaintList) {
            if (complaint.getComplaintId() >= complaintId) {
                complaintId = complaint.getComplaintId() + 1;
            }
        }

        ComplaintRegistration registration = new ComplaintRegistration(
                complaintDetails, category, propertyId, clientId
        );

        Complaint complaint = new Complaint(
                complaintId,
                complaintDetails,
                category,
                "Low",
                "Pending",
                LocalDate.now()
        );

        ComplaintData.registrationList.add(registration);
        ComplaintData.complaintList.add(complaint);

        complaintIdField.setText(String.valueOf(complaintId));

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Complaint Registered Successfully");
        alert.setContentText("Complaint ID: " + complaintId
                + "\nClient ID: " + clientId
                + "\nProperty ID: " + propertyId);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void openEscalationPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("/com/example/realestatecompany/officer/complaint-escalation.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) escalationPageButton.getScene().getWindow();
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
    public void openPriorityPage() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    getClass().getResource("complaint-priority.fxml")
            );

            Scene scene = new Scene(fxmlLoader.load());

            Stage stage = (Stage) priorityPageButton.getScene().getWindow();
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
}
