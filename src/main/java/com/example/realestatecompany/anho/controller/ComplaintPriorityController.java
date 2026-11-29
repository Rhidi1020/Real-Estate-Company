package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.ComplaintData;
import com.example.realestatecompany.anho.model.Complaint;
import javafx.scene.control.Alert;


import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ComplaintPriorityController {
    @javafx.fxml.FXML
    private ComboBox<String> newPriorityComboBox;
    @javafx.fxml.FXML
    private TextArea complaintDetailsTextArea;
    @javafx.fxml.FXML
    private TextField complaintIdField;
    @javafx.fxml.FXML
    private TextField currentPriorityField;
    private Complaint searchedComplaint;

    @javafx.fxml.FXML
    public void initialize() {
        newPriorityComboBox.getItems().addAll(
                "Low",
                "Medium",
                "High",
                "Urgent"
        );
    }

    @javafx.fxml.FXML
    public void clearButton() {
        complaintIdField.clear();
        complaintDetailsTextArea.clear();
        currentPriorityField.clear();
        newPriorityComboBox.getSelectionModel().clearSelection();
        searchedComplaint = null;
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
            currentPriorityField.clear();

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
                        + "\nStatus: " + searchedComplaint.getStatus()
                        + "\nComplaint Date: " + searchedComplaint.getComplaintDate()
        );

        currentPriorityField.setText(searchedComplaint.getPriority());
    }

    @javafx.fxml.FXML
    public void assignPriorityButton() {
        if (searchedComplaint == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Complaint Not Selected");
            alert.setContentText("Please search for a complaint first.");
            alert.showAndWait();
            return;
        }

        String newPriority = newPriorityComboBox.getValue();

        if (newPriority == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Input Error");
            alert.setHeaderText("Priority Not Selected");
            alert.setContentText("Please select a new priority.");
            alert.showAndWait();
            return;
        }

        searchedComplaint.setPriority(newPriority);

        currentPriorityField.setText(newPriority);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText("Priority Assigned Successfully");
        alert.setContentText(
                "Complaint ID: " + searchedComplaint.getComplaintId()
                        + "\nNew Priority: " + newPriority
        );
        alert.showAndWait();
    }
}
