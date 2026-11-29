
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Material;
import com.example.realestatecompany.afia.model.MaterialRequest;
import com.example.realestatecompany.afia.model.Project;
import com.example.realestatecompany.afia.model.Quotation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class SubmitMaterialQuotationController {

    @FXML
    private DatePicker deliveryDatePicker;

    @FXML
    private TextField quotedPriceTextField;

    @FXML
    private ComboBox<String> materialRequestComboBox;

    private ArrayList<MaterialRequest> requestList;
    private ArrayList<Project> projectList;
    private ArrayList<Material> materialList;

    @FXML
    public void initialize() {

        requestList = new ArrayList<MaterialRequest>();
        projectList = new ArrayList<Project>();
        materialList = new ArrayList<Material>();

        File f = new File("Project.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        Project p = (Project) ois.readObject();
                        projectList.add(p);
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Error loading projects.");
                a.showAndWait();
            }
        }

        f = new File("Material.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        Material m = (Material) ois.readObject();
                        materialList.add(m);
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Error loading materials.");
                a.showAndWait();
            }
        }

        f = new File("MaterialRequest.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        MaterialRequest mr = (MaterialRequest) ois.readObject();
                        requestList.add(mr);

                        String projectName = mr.getProjectId();
                        String materialName = mr.getMaterialId();

                        for (Project p : projectList) {
                            if (p.getProjectId().equals(mr.getProjectId())) {
                                projectName = p.getName();
                                break;
                            }
                        }

                        for (Material m : materialList) {
                            if (m.getMaterialId().equals(mr.getMaterialId())) {
                                materialName = m.getName();
                                break;
                            }
                        }

                        materialRequestComboBox.getItems().add(
                                mr.getRequestId() + " - " +
                                        projectName + " - " +
                                        materialName + " - Quantity: " +
                                        mr.getQuantity()
                        );
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Error loading material requests.");
                a.showAndWait();
            }
        }
    }

    @FXML
    public void submitQuotationButtonOnAction(ActionEvent actionEvent) {

        if (materialRequestComboBox.getValue() == null ||
                quotedPriceTextField.getText().trim().isEmpty() ||
                deliveryDatePicker.getValue() == null) {

            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please fill in all the fields.");
            a.showAndWait();
            return;
        }

        double quotedPrice;

        try {
            quotedPrice = Double.parseDouble(quotedPriceTextField.getText());

            if (quotedPrice <= 0) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Quoted price must be greater than zero.");
                a.showAndWait();
                return;
            }

        } catch (NumberFormatException e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please enter a valid quoted price.");
            a.showAndWait();
            return;
        }

        LocalDate deliveryDate = deliveryDatePicker.getValue();

        if (deliveryDate.isBefore(LocalDate.now())) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Delivery date cannot be in the past.");
            a.showAndWait();
            return;
        }

        MaterialRequest selectedRequest = null;
        String selectedText = materialRequestComboBox.getValue();

        for (MaterialRequest mr : requestList) {

            String projectName = mr.getProjectId();
            String materialName = mr.getMaterialId();

            for (Project p : projectList) {
                if (p.getProjectId().equals(mr.getProjectId())) {
                    projectName = p.getName();
                    break;
                }
            }

            for (Material m : materialList) {
                if (m.getMaterialId().equals(mr.getMaterialId())) {
                    materialName = m.getName();
                    break;
                }
            }

            String displayText = mr.getRequestId() + " - " +
                    projectName + " - " +
                    materialName + " - Quantity: " +
                    mr.getQuantity();

            if (displayText.equals(selectedText)) {
                selectedRequest = mr;
                break;
            }
        }

        if (selectedRequest == null) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Please select a valid material request.");
            a.showAndWait();
            return;
        }

        ArrayList<Quotation> quotationList = new ArrayList<Quotation>();

        File f = new File("Quotation.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        Quotation q = (Quotation) ois.readObject();
                        quotationList.add(q);
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                Alert a = new Alert(Alert.AlertType.ERROR);
                a.setContentText("Error loading existing quotations.");
                a.showAndWait();
                return;
            }
        }

        String quotationId = "QUO-" + (quotationList.size() + 1);

        Quotation newQuotation = new Quotation(
                quotationId,
                selectedRequest.getRequestId(),
                quotedPrice,
                deliveryDate
        );

        try {
            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newQuotation);
            oos.close();

            quotationList.add(newQuotation);

            Alert a = new Alert(Alert.AlertType.INFORMATION);
            a.setContentText("Quotation submitted successfully. Quotation ID: " + quotationId);
            a.showAndWait();

            materialRequestComboBox.setValue(null);
            quotedPriceTextField.clear();
            deliveryDatePicker.setValue(null);

        } catch (Exception e) {
            Alert a = new Alert(Alert.AlertType.ERROR);
            a.setContentText("Error saving quotation.");
            a.showAndWait();
        }
    }
}
