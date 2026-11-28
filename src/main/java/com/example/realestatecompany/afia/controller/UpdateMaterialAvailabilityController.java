
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.afia.model.Material;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.*;
import java.util.ArrayList;

public class UpdateMaterialAvailabilityController {

    @FXML
    private ComboBox<String> materialComboBox;
    @FXML
    private Label currentAvailabilityLabel;
    @FXML
    private TextField newAvailableQuantityTextField;

    private ArrayList<Material> materialList;

    @FXML
    public void initialize() {
        materialList = new ArrayList<>();

        File file = new File("Material.bin");

        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {

                while (true) {
                    try {
                        Material material = (Material) ois.readObject();
                        materialList.add(material);
                        materialComboBox.getItems().add(material.getMaterialId() + " - " + material.getName());
                    } catch (EOFException e) {
                        break;
                    }
                }

            } catch (IOException | ClassNotFoundException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error loading materials.");
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void materialComboBoxOnAction(ActionEvent actionEvent) {
        String selectedMaterial = materialComboBox.getValue();

        if (selectedMaterial != null) {
            for (Material material : materialList) {
                if (selectedMaterial.equals(material.getMaterialId() + " - " + material.getName())) {

                    if (material.getAvailableQuantity() > 0) {
                        currentAvailabilityLabel.setText("Current Availability: Available (" + material.getAvailableQuantity() + ")");
                    } else {
                        currentAvailabilityLabel.setText("Current Availability: Unavailable");
                    }

                    break;
                }
            }
        }
    }

    @FXML
    public void updateAvailabilityButtonOnAction(ActionEvent actionEvent) {
        String selectedMaterial = materialComboBox.getValue();
        String quantityText = newAvailableQuantityTextField.getText();

        if (selectedMaterial == null || quantityText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select a material and enter the new available quantity.");
            alert.showAndWait();
            return;
        }

        try {
            double newQuantity = Double.parseDouble(quantityText);

            if (newQuantity < 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Available quantity cannot be negative.");
                alert.showAndWait();
                return;
            }

            for (Material material : materialList) {
                if (selectedMaterial.equals(material.getMaterialId() + " - " + material.getName())) {

                    double oldQuantity = material.getAvailableQuantity();

                    material.updateAvailability(newQuantity);

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Material.bin"))) {
                        for (Material m : materialList) {
                            oos.writeObject(m);
                        }
                    } catch (IOException e) {
                        material.setAvailableQuantity(oldQuantity);

                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setContentText("Error updating material availability.");
                        alert.showAndWait();
                        return;
                    }

                    if (newQuantity > 0) {
                        currentAvailabilityLabel.setText("Current Availability: Available (" + newQuantity + ")");
                    } else {
                        currentAvailabilityLabel.setText("Current Availability: Unavailable");
                    }

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setContentText("Material availability updated successfully.");
                    alert.showAndWait();

                    newAvailableQuantityTextField.clear();
                    break;
                }
            }

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter a valid numeric quantity.");
            alert.showAndWait();
        }
    }
}
