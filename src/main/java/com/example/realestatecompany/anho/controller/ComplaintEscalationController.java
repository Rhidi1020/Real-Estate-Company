package com.example.realestatecompany.anho.controller;
import com.example.realestatecompany.anho.ComplaintData;
import com.example.realestatecompany.anho.model.Complaint;
import com.example.realestatecompany.anho.model.ComplaintEscalation;
import java.time.LocalDate;


import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ComplaintEscalationController {
    @javafx.fxml.FXML
    private TextArea escalationReasonTextArea;
    @javafx.fxml.FXML
    private TextArea complaintDetailsTextArea;
    @javafx.fxml.FXML
    private TextField complaintIdField;
    @javafx.fxml.FXML
    private DatePicker escalationDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> departmentComboBox;
    private Complaint searchedComplaint;

    @javafx.fxml.FXML
    public void initialize(){
        departmentComboBox.getItems().addAll("Maintenance", "Finance", "Sales", "Legal", "Customer Support");

    }


    @javafx.fxml.FXML
    public void clearButton() {
        complaintIdField.clear();
        complaintDetailsTextArea.clear();
        escalationReasonTextArea.clear();

        departmentComboBox.getSelectionModel().clearSelection();
        escalationDatePicker.setValue(null);

        searchedComplaint = null;
    }

    @javafx.fxml.FXML
    public void escalateComplaintButton() {
        if (searchedComplaint == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Complaint Not Selected");
            alert.setContentText("Please search for a complaint first.");
            alert.showAndWait();
            return;
        }

        String reason = escalationReasonTextArea.getText();
        String department = departmentComboBox.getValue();
        LocalDate escalationDate = escalationDatePicker.getValue();

        if (reason.isEmpty() || department == null || escalationDate == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Missing Information");
            alert.setContentText("Please enter the reason, select a department, and choose an escalation date.");
            alert.showAndWait();
            return;
        }

        if (escalationDate.isAfter(LocalDate.now())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Date");
            alert.setHeaderText("Future Date Not Allowed");
            alert.setContentText("Escalation date cannot be in the future.");
            alert.showAndWait();
            return;
        }

        int escalationId = 1;

        for (ComplaintEscalation escalation : ComplaintData.escalationList) {
            if (escalation.getEscalationId() >= escalationId) {
                escalationId = escalation.getEscalationId() + 1;
            }
        }

        ComplaintEscalation escalation = new ComplaintEscalation(
                escalationId,
                searchedComplaint.getComplaintId(),
                escalationDate,
                reason,
                department
        );

        ComplaintData.escalationList.add(escalation);

        searchedComplaint.setStatus("Escalated");

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Complaint Escalated Successfully");
        alert.setContentText(
                "Escalation ID: " + escalationId
                        + "\nComplaint ID: " + searchedComplaint.getComplaintId()
                        + "\nDepartment: " + department
                        + "\nEscalation Date: " + escalationDate
        );
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void searchComplaintButton() {
        String complaintIdText = complaintIdField.getText();

        if (complaintIdText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Complaint ID Missing");
            alert.setContentText("Please enter a Complaint ID.");
            alert.showAndWait();
            return;
        }

        int complaintId;

        try {
            complaintId = Integer.parseInt(complaintIdText);

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Invalid Complaint ID");
            alert.setContentText("Complaint ID must contain numbers only.");
            alert.showAndWait();
            return;
        }

        searchedComplaint = null;

        for (Complaint complaint : ComplaintData.complaintList) {
            if (complaint.getComplaintId() == complaintId) {
                searchedComplaint = complaint;
                break;
            }
        }

        if (searchedComplaint == null) {
            complaintDetailsTextArea.clear();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Search Result");
            alert.setHeaderText("Complaint Not Found");
            alert.setContentText("No complaint exists with ID " + complaintId + ".");
            alert.showAndWait();
            return;
        }

        complaintDetailsTextArea.setText(
                "Complaint ID: " + searchedComplaint.getComplaintId()
                        + "\nComplaint Details: " + searchedComplaint.getComplaintDetails()
                        + "\nCategory: " + searchedComplaint.getCategory()
                        + "\nPriority: " + searchedComplaint.getPriority()
                        + "\nStatus: " + searchedComplaint.getStatus()
                        + "\nComplaint Date: " + searchedComplaint.getComplaintDate()
        );

    }
    }

