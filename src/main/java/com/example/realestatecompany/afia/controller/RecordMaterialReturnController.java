
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Delivery;
import com.example.realestatecompany.afia.model.Material;
import com.example.realestatecompany.afia.model.MaterialRequest;
import com.example.realestatecompany.afia.model.MaterialReturn;
import com.example.realestatecompany.afia.model.Quotation;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class RecordMaterialReturnController {

    @FXML
    private ComboBox<String> materialComboBox;

    @FXML
    private DatePicker returnDatePicker;

    @FXML
    private TextField returnQuantityTextField;

    @FXML
    private ComboBox<String> reasonComboBox;

    @FXML
    private ComboBox<String> deliveryComboBox;

    private ArrayList<Material> materialList = new ArrayList<>();
    private ArrayList<Delivery> deliveryList = new ArrayList<>();
    private ArrayList<Quotation> quotationList = new ArrayList<>();
    private ArrayList<MaterialRequest> requestList = new ArrayList<>();
    private ArrayList<MaterialReturn> returnList = new ArrayList<>();

    @FXML
    public void initialize() {

        reasonComboBox.getItems().addAll("Damaged", "Defective", "Excess Material");

        File materialFile = new File("Material.bin");

        if (materialFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(materialFile))) {
                while (true) {
                    try {
                        Material material = (Material) ois.readObject();
                        materialList.add(material);
                        materialComboBox.getItems().add(
                                material.getMaterialId() + " - " + material.getName()
                        );
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading materials.");
            }
        }

        File quotationFile = new File("Quotation.bin");

        if (quotationFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(quotationFile))) {
                while (true) {
                    try {
                        quotationList.add((Quotation) ois.readObject());
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading quotations.");
            }
        }

        File requestFile = new File("MaterialRequest.bin");

        if (requestFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(requestFile))) {
                while (true) {
                    try {
                        requestList.add((MaterialRequest) ois.readObject());
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading material requests.");
            }
        }

        File deliveryFile = new File("Delivery.bin");

        if (deliveryFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(deliveryFile))) {
                while (true) {
                    try {
                        Delivery delivery = (Delivery) ois.readObject();

                        deliveryList.add(delivery);
                        deliveryComboBox.getItems().add(
                                delivery.getDeliveryId() + " - " + delivery.getQuotationId()
                        );
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading deliveries.");
            }
        }

        File returnFile = new File("MaterialReturn.bin");

        if (returnFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(returnFile))) {
                while (true) {
                    try {
                        returnList.add((MaterialReturn) ois.readObject());
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading return records.");
            }
        }
    }

    @FXML
    public void recordReturnButtonOnAction(javafx.event.ActionEvent actionEvent) {

        String selectedDelivery = deliveryComboBox.getValue();
        String selectedMaterial = materialComboBox.getValue();
        String quantityText = returnQuantityTextField.getText();
        LocalDate returnDate = returnDatePicker.getValue();
        String reason = reasonComboBox.getValue();

        if (selectedDelivery == null || selectedMaterial == null ||
                quantityText.isEmpty() || returnDate == null || reason == null) {
            showAlert(Alert.AlertType.ERROR, "Please complete all fields.");
            return;
        }

        double quantity;

        try {
            quantity = Double.parseDouble(quantityText);

            if (quantity <= 0) {
                showAlert(Alert.AlertType.ERROR, "Returned quantity must be greater than zero.");
                return;
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Please enter a valid numeric quantity.");
            return;
        }

        Delivery selectedDeliveryObject = null;

        for (Delivery delivery : deliveryList) {
            if ((delivery.getDeliveryId() + " - " + delivery.getQuotationId()).equals(selectedDelivery)) {
                selectedDeliveryObject = delivery;
                break;
            }
        }

        Material selectedMaterialObject = null;

        for (Material material : materialList) {
            if ((material.getMaterialId() + " - " + material.getName()).equals(selectedMaterial)) {
                selectedMaterialObject = material;
                break;
            }
        }

        if (selectedDeliveryObject == null || selectedMaterialObject == null) {
            showAlert(Alert.AlertType.ERROR, "Invalid delivery or material selection.");
            return;
        }

        String relatedMaterialId = null;

        for (Quotation quotation : quotationList) {
            if (quotation.getQuotationId().equals(selectedDeliveryObject.getQuotationId())) {
                for (MaterialRequest request : requestList) {
                    if (request.getRequestId().equals(quotation.getRequestId())) {
                        relatedMaterialId = request.getMaterialId();
                        break;
                    }
                }
                break;
            }
        }

        if (relatedMaterialId == null || !relatedMaterialId.equals(selectedMaterialObject.getMaterialId())) {
            showAlert(Alert.AlertType.ERROR, "The selected material does not belong to this delivery.");
            return;
        }

        double alreadyReturned = 0;

        for (MaterialReturn materialReturn : returnList) {
            if (materialReturn.getDeliveryId().equals(selectedDeliveryObject.getDeliveryId())) {
                alreadyReturned += materialReturn.getQuantity();
            }
        }

        if (alreadyReturned + quantity > selectedDeliveryObject.getQuantity()) {
            showAlert(Alert.AlertType.ERROR, "Returned quantity exceeds the delivered quantity.");
            return;
        }

        String returnId = "RET-" + (returnList.size() + 1);

        MaterialReturn materialReturn = new MaterialReturn(
                returnId,
                selectedDeliveryObject.getDeliveryId(),
                selectedMaterialObject.getMaterialId(),
                quantity,
                returnDate,
                reason
        );

        File file = new File("MaterialReturn.bin");

        try {
            if (file.exists() && file.length() > 0) {
                try (AppendableObjectOutputStream oos =
                             new AppendableObjectOutputStream(new FileOutputStream(file, true))) {
                    oos.writeObject(materialReturn);
                }
            } else {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                    oos.writeObject(materialReturn);
                }
            }

            returnList.add(materialReturn);

            showAlert(Alert.AlertType.INFORMATION, "Material return recorded successfully.");

            deliveryComboBox.setValue(null);
            materialComboBox.setValue(null);
            returnQuantityTextField.clear();
            returnDatePicker.setValue(null);
            reasonComboBox.setValue(null);

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error recording material return.");
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
