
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

public class UpdateMaterialPriceController {

    @FXML
    private TextField newUnitPriceTextField;
    @FXML
    private ComboBox<String> materialComboBox;
    @FXML
    private Label currentPriceLabel;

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

        for (Material material : materialList) {
            if (selectedMaterial.equals(material.getMaterialId() + " - " + material.getName())) {
                currentPriceLabel.setText("Current Unit Price: Tk " + material.getUnitPrice());
                break;
            }
        }
    }

    @FXML
    public void updatePriceButtonOnAction(ActionEvent actionEvent) {
        String selectedMaterial = materialComboBox.getValue();
        String newPriceText = newUnitPriceTextField.getText();

        if (selectedMaterial == null || newPriceText.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please select a material and enter the new unit price.");
            alert.showAndWait();
            return;
        }

        try {
            double newPrice = Double.parseDouble(newPriceText);

            if (newPrice <= 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("New unit price must be greater than zero.");
                alert.showAndWait();
                return;
            }

            for (Material material : materialList) {
                if (selectedMaterial.equals(material.getMaterialId() + " - " + material.getName())) {

                    double oldPrice = material.getUnitPrice();

                    if (material.updateUnitPrice(newPrice)) {
                        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("Material.bin"))) {
                            for (Material m : materialList) {
                                oos.writeObject(m);
                            }
                        } catch (IOException e) {
                            material.setUnitPrice(oldPrice);

                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setContentText("Error updating material price.");
                            alert.showAndWait();
                            return;
                        }

                        currentPriceLabel.setText("Current Unit Price: Tk " + material.getUnitPrice());

                        Alert alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setContentText("Material price updated successfully.");
                        alert.showAndWait();

                        newUnitPriceTextField.clear();
                    }
                    break;
                }
            }

        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter a valid numeric price.");
            alert.showAndWait();
        }
    }
}
