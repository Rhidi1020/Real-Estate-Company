
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.afia.model.Material;
import com.example.realestatecompany.afia.model.MaterialRequest;
import com.example.realestatecompany.afia.model.Project;
import com.example.realestatecompany.afia.model.Quotation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;

import java.io.*;
import java.util.ArrayList;

public class ReviewApproveMaterialQuotationController {

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private Label quotationDetailsLabel;

    @FXML
    private ComboBox<String> quotationComboBox;

    private ArrayList<Quotation> quotationList = new ArrayList<>();
    private ArrayList<MaterialRequest> requestList = new ArrayList<>();
    private ArrayList<Project> projectList = new ArrayList<>();
    private ArrayList<Material> materialList = new ArrayList<>();

    @FXML
    public void initialize() {

        try {
            ObjectInputStream quotationInput = new ObjectInputStream(
                    new FileInputStream("Quotation.bin"));

            try {
                while (true) {
                    quotationList.add((Quotation) quotationInput.readObject());
                }
            } catch (Exception e) {
                quotationInput.close();
            }

            ObjectInputStream requestInput = new ObjectInputStream(
                    new FileInputStream("MaterialRequest.bin"));

            try {
                while (true) {
                    requestList.add((MaterialRequest) requestInput.readObject());
                }
            } catch (Exception e) {
                requestInput.close();
            }

            ObjectInputStream projectInput = new ObjectInputStream(
                    new FileInputStream("Project.bin"));

            try {
                while (true) {
                    projectList.add((Project) projectInput.readObject());
                }
            } catch (Exception e) {
                projectInput.close();
            }

            ObjectInputStream materialInput = new ObjectInputStream(
                    new FileInputStream("Material.bin"));

            try {
                while (true) {
                    materialList.add((Material) materialInput.readObject());
                }
            } catch (Exception e) {
                materialInput.close();
            }

            for (Quotation quotation : quotationList) {
                if ("Pending".equals(quotation.getStatus())) {
                    quotationComboBox.getItems().add(quotation.getQuotationId());
                }
            }

            statusComboBox.getItems().addAll("Approved", "Rejected");

            if (quotationComboBox.getItems().isEmpty()) {
                showAlert(Alert.AlertType.INFORMATION,
                        "No pending quotations are available.");
            }

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR,
                    "Error loading quotation information.");
        }
    }

    @FXML
    public void quotationComboBoxOnAction(ActionEvent actionEvent) {

        String selectedId = quotationComboBox.getValue();

        if (selectedId == null) {
            return;
        }

        for (Quotation quotation : quotationList) {

            if (quotation.getQuotationId().equals(selectedId)) {

                String projectName = "Not Found";
                String materialName = "Not Found";
                String requestedQuantity = "Not Found";
                String requiredDate = "Not Found";
                String priority = "Not Found";

                for (MaterialRequest request : requestList) {

                    if (request.getRequestId().equals(
                            quotation.getRequestId())) {

                        requestedQuantity = String.valueOf(
                                request.getQuantity());

                        requiredDate = String.valueOf(
                                request.getRequiredDate());

                        priority = request.getPriority();

                        for (Project project : projectList) {
                            if (project.getProjectId().equals(
                                    request.getProjectId())) {
                                projectName = project.getName();
                                break;
                            }
                        }

                        for (Material material : materialList) {
                            if (material.getMaterialId().equals(
                                    request.getMaterialId())) {
                                materialName = material.getName();
                                break;
                            }
                        }

                        break;
                    }
                }

                quotationDetailsLabel.setText(
                        "Quotation ID: " + quotation.getQuotationId() +
                                "\nRequest ID: " + quotation.getRequestId() +
                                "\nProject: " + projectName +
                                "\nMaterial: " + materialName +
                                "\nRequested Quantity: " + requestedQuantity +
                                "\nQuoted Price: " + quotation.getQuotedPrice() +
                                "\nProposed Delivery Date: " + quotation.getDeliveryDate() +
                                "\nRequired Date: " + requiredDate +
                                "\nPriority: " + priority +
                                "\nCurrent Status: " + quotation.getStatus()
                );

                statusComboBox.setValue(null);
                break;
            }
        }
    }

    @FXML
    public void updateStatusButtonOnAction(ActionEvent actionEvent) {

        String selectedId = quotationComboBox.getValue();
        String newStatus = statusComboBox.getValue();

        if (selectedId == null || newStatus == null) {
            showAlert(Alert.AlertType.WARNING,
                    "Please select a quotation and its status.");
            return;
        }

        for (Quotation quotation : quotationList) {

            if (quotation.getQuotationId().equals(selectedId)) {

                String oldStatus = quotation.getStatus();

                quotation.setStatus(newStatus);

                try {
                    ObjectOutputStream output = new ObjectOutputStream(
                            new FileOutputStream("Quotation.bin"));

                    for (Quotation savedQuotation : quotationList) {
                        output.writeObject(savedQuotation);
                    }

                    output.close();

                    quotationComboBox.getItems().remove(selectedId);
                    quotationComboBox.setValue(null);
                    statusComboBox.setValue(null);
                    quotationDetailsLabel.setText("Quotation Details");

                    showAlert(Alert.AlertType.INFORMATION,
                            "Quotation status updated successfully.");

                    if (quotationComboBox.getItems().isEmpty()) {
                        showAlert(Alert.AlertType.INFORMATION,
                                "No more pending quotations are available.");
                    }

                } catch (Exception e) {

                    quotation.setStatus(oldStatus);

                    showAlert(Alert.AlertType.ERROR,
                            "Error updating quotation status.");
                }

                break;
            }
        }
    }

    private void showAlert(Alert.AlertType type, String message) {

        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
