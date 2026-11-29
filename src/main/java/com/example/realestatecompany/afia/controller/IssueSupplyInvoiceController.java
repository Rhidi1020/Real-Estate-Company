
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Delivery;
import com.example.realestatecompany.afia.model.Invoice;
import com.example.realestatecompany.afia.model.MaterialRequest;
import com.example.realestatecompany.afia.model.MaterialReturn;
import com.example.realestatecompany.afia.model.Quotation;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class IssueSupplyInvoiceController {

    @FXML
    private ComboBox<String> deliveryComboBox;
    @FXML
    private Label quotedPriceLabel;
    @FXML
    private Label requestedQuantityLabel;
    @FXML
    private Label deliveredQuantityLabel;
    @FXML
    private Label returnedQuantityLabel;
    @FXML
    private Label acceptedQuantityLabel;
    @FXML
    private Label invoiceAmountLabel;
    @FXML
    private DatePicker invoiceDatePicker;

    private ArrayList<Delivery> deliveryList = new ArrayList<>();
    private ArrayList<Quotation> quotationList = new ArrayList<>();
    private ArrayList<MaterialRequest> requestList = new ArrayList<>();
    private ArrayList<MaterialReturn> returnList = new ArrayList<>();
    private ArrayList<Invoice> invoiceList = new ArrayList<>();

    @FXML
    public void initialize() {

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
                showAlert(Alert.AlertType.ERROR, "Error loading deliveries.");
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
                showAlert(Alert.AlertType.ERROR, "Error loading material returns.");
            }
        }

        File invoiceFile = new File("Invoice.bin");

        if (invoiceFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(invoiceFile))) {
                while (true) {
                    try {
                        invoiceList.add((Invoice) ois.readObject());
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (Exception e) {
                showAlert(Alert.AlertType.ERROR, "Error loading invoices.");
            }
        }

        for (Delivery delivery : deliveryList) {
            boolean alreadyInvoiced = false;

            for (Invoice invoice : invoiceList) {
                if (invoice.getDeliveryId().equals(delivery.getDeliveryId())) {
                    alreadyInvoiced = true;
                    break;
                }
            }

            if (!alreadyInvoiced && delivery.getStatus().equals("Delivered")) {
                deliveryComboBox.getItems().add(
                        delivery.getDeliveryId() + " - " + delivery.getQuotationId()
                );
            }
        }
    }

    @FXML
    public void deliveryComboBoxOnAction(javafx.event.ActionEvent actionEvent) {

        String selectedDelivery = deliveryComboBox.getValue();

        if (selectedDelivery == null) {
            return;
        }

        Delivery selectedDeliveryObject = null;

        for (Delivery delivery : deliveryList) {
            if ((delivery.getDeliveryId() + " - " + delivery.getQuotationId()).equals(selectedDelivery)) {
                selectedDeliveryObject = delivery;
                break;
            }
        }

        if (selectedDeliveryObject == null) {
            return;
        }

        Quotation selectedQuotation = null;

        for (Quotation quotation : quotationList) {
            if (quotation.getQuotationId().equals(selectedDeliveryObject.getQuotationId())) {
                selectedQuotation = quotation;
                break;
            }
        }

        if (selectedQuotation == null) {
            return;
        }

        MaterialRequest selectedRequest = null;

        for (MaterialRequest request : requestList) {
            if (request.getRequestId().equals(selectedQuotation.getRequestId())) {
                selectedRequest = request;
                break;
            }
        }

        if (selectedRequest == null || selectedRequest.getQuantity() <= 0) {
            return;
        }

        double returnedQuantity = 0;

        for (MaterialReturn materialReturn : returnList) {
            if (materialReturn.getDeliveryId().equals(selectedDeliveryObject.getDeliveryId())) {
                returnedQuantity += materialReturn.getQuantity();
            }
        }

        double unitPrice = selectedQuotation.getQuotedPrice() / selectedRequest.getQuantity();
        double acceptedQuantity = selectedDeliveryObject.getQuantity() - returnedQuantity;
        double invoiceAmount = unitPrice * acceptedQuantity;

        quotedPriceLabel.setText("Quoted Unit Price: Tk " + unitPrice);
        requestedQuantityLabel.setText("Requested Quantity: " + selectedRequest.getQuantity());
        deliveredQuantityLabel.setText("Delivered Quantity: " + selectedDeliveryObject.getQuantity());
        returnedQuantityLabel.setText("Returned Quantity: " + returnedQuantity);
        acceptedQuantityLabel.setText("Accepted Quantity: " + acceptedQuantity);
        invoiceAmountLabel.setText("Total Invoice Amount: Tk " + invoiceAmount);
    }

    @FXML
    public void issueInvoiceButtonOnAction(javafx.event.ActionEvent actionEvent) {

        String selectedDelivery = deliveryComboBox.getValue();
        LocalDate invoiceDate = invoiceDatePicker.getValue();

        if (selectedDelivery == null || invoiceDate == null) {
            showAlert(Alert.AlertType.ERROR, "Please complete all fields.");
            return;
        }

        if (invoiceDate.isAfter(LocalDate.now())) {
            showAlert(Alert.AlertType.ERROR, "Invoice date cannot be in the future.");
            return;
        }

        Delivery selectedDeliveryObject = null;

        for (Delivery delivery : deliveryList) {
            if ((delivery.getDeliveryId() + " - " + delivery.getQuotationId()).equals(selectedDelivery)) {
                selectedDeliveryObject = delivery;
                break;
            }
        }

        if (selectedDeliveryObject == null) {
            showAlert(Alert.AlertType.ERROR, "Invalid delivery selection.");
            return;
        }

        Quotation selectedQuotation = null;

        for (Quotation quotation : quotationList) {
            if (quotation.getQuotationId().equals(selectedDeliveryObject.getQuotationId())) {
                selectedQuotation = quotation;
                break;
            }
        }

        if (selectedQuotation == null) {
            showAlert(Alert.AlertType.ERROR, "Quotation not found.");
            return;
        }

        MaterialRequest selectedRequest = null;

        for (MaterialRequest request : requestList) {
            if (request.getRequestId().equals(selectedQuotation.getRequestId())) {
                selectedRequest = request;
                break;
            }
        }

        if (selectedRequest == null || selectedRequest.getQuantity() <= 0) {
            showAlert(Alert.AlertType.ERROR, "Material request not found.");
            return;
        }

        double returnedQuantity = 0;

        for (MaterialReturn materialReturn : returnList) {
            if (materialReturn.getDeliveryId().equals(selectedDeliveryObject.getDeliveryId())) {
                returnedQuantity += materialReturn.getQuantity();
            }
        }

        double acceptedQuantity = selectedDeliveryObject.getQuantity() - returnedQuantity;

        if (acceptedQuantity <= 0) {
            showAlert(Alert.AlertType.ERROR, "There is no accepted quantity to invoice.");
            return;
        }

        double unitPrice = selectedQuotation.getQuotedPrice() / selectedRequest.getQuantity();
        double invoiceAmount = unitPrice * acceptedQuantity;

        String invoiceId = "INV-" + (invoiceList.size() + 1);

        Invoice invoice = new Invoice(
                invoiceId,
                selectedDeliveryObject.getDeliveryId(),
                invoiceAmount,
                invoiceDate
        );

        File file = new File("Invoice.bin");

        try {
            if (file.exists() && file.length() > 0) {
                try (AppendableObjectOutputStream oos =
                             new AppendableObjectOutputStream(new FileOutputStream(file, true))) {
                    oos.writeObject(invoice);
                }
            } else {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                    oos.writeObject(invoice);
                }
            }

            invoiceList.add(invoice);

            showAlert(Alert.AlertType.INFORMATION,
                    "Invoice issued successfully. Invoice ID: " + invoiceId);

            deliveryComboBox.setValue(null);
            invoiceDatePicker.setValue(null);

        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error issuing invoice.");
        }
    }

    private void showAlert(Alert.AlertType type, String message) {
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
