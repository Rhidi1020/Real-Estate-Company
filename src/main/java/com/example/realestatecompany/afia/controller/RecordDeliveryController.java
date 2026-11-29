
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Delivery;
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
import java.util.ArrayList;

public class RecordDeliveryController {

    @FXML
    private DatePicker deliveryDatePicker;
    @FXML
    private ComboBox<String> quotationComboBox;
    @FXML
    private TextField deliveryQuantityTextField;

    private ArrayList<Quotation> quotationList = new ArrayList<>();
    private ArrayList<Delivery> deliveryList = new ArrayList<>();

    @FXML
    public void initialize() {

        File quotationFile = new File("Quotation.bin");

        if (quotationFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(quotationFile))) {
                while (true) {
                    try {
                        Quotation quotation = (Quotation) ois.readObject();

                        if (quotation.getStatus().equals("Approved")) {
                            quotationList.add(quotation);
                            quotationComboBox.getItems().add(
                                    quotation.getQuotationId() + " - " + quotation.getRequestId()
                            );
                        }
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error loading quotations.");
                alert.showAndWait();
            }
        }

        File deliveryFile = new File("Delivery.bin");

        if (deliveryFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(deliveryFile))) {
                while (true) {
                    try {
                        Delivery delivery = (Delivery) ois.readObject();
                        deliveryList.add(delivery);
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Error loading delivery records.");
                alert.showAndWait();
            }
        }
    }

    @FXML
    public void recordDeliveryButtonOnAction(javafx.event.ActionEvent actionEvent) {

        String selectedQuotation = quotationComboBox.getValue();
        String quantityText = deliveryQuantityTextField.getText();
        java.time.LocalDate deliveryDate = deliveryDatePicker.getValue();

        if (selectedQuotation == null || quantityText.isEmpty() || deliveryDate == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please complete all fields.");
            alert.showAndWait();
            return;
        }

        double quantity;

        try {
            quantity = Double.parseDouble(quantityText);

            if (quantity <= 0) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Delivered quantity must be greater than zero.");
                alert.showAndWait();
                return;
            }
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Please enter a valid numeric quantity.");
            alert.showAndWait();
            return;
        }

        Quotation selectedQuotationObject = null;

        for (Quotation quotation : quotationList) {
            String quotationDetails = quotation.getQuotationId() + " - " + quotation.getRequestId();

            if (quotationDetails.equals(selectedQuotation)) {
                selectedQuotationObject = quotation;
                break;
            }
        }

        if (selectedQuotationObject == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Invalid quotation selection.");
            alert.showAndWait();
            return;
        }

        String deliveryId = "DEL-" + (deliveryList.size() + 1);

        Delivery delivery = new Delivery(
                deliveryId,
                selectedQuotationObject.getQuotationId(),
                quantity
        );

        delivery.recordDelivery(deliveryDate);

        File file = new File("Delivery.bin");

        try {
            if (file.exists() && file.length() > 0) {
                try (AppendableObjectOutputStream oos =
                             new AppendableObjectOutputStream(new FileOutputStream(file, true))) {
                    oos.writeObject(delivery);
                }
            } else {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                    oos.writeObject(delivery);
                }
            }

            deliveryList.add(delivery);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Delivery recorded successfully.");
            alert.showAndWait();

            quotationComboBox.setValue(null);
            deliveryQuantityTextField.clear();
            deliveryDatePicker.setValue(null);

        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error recording delivery.");
            alert.showAndWait();
        }
    }
}
