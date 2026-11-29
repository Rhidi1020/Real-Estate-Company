
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.afia.model.Delivery;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class GenerateDeliveryHistoryReportController {

    @FXML
    private TableColumn<Delivery, Double> quantityColumn;
    @FXML
    private TableColumn<Delivery, Object> deliveryDateColumn;
    @FXML
    private TableColumn<Delivery, String> statusColumn;
    @FXML
    private TableColumn<Delivery, String> deliveryIdColumn;
    @FXML
    private TableColumn<Delivery, String> quotationIdColumn;
    @FXML
    private TableView<Delivery> deliveryHistoryTableView;

    private ObservableList<Delivery> deliveryList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        deliveryIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("deliveryId"));

        quotationIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("quotationId"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        deliveryDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("deliveryDate"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        File file = new File("Delivery.bin");

        if (file.exists()) {
            try (ObjectInputStream ois =
                         new ObjectInputStream(new FileInputStream(file))) {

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
                alert.setContentText("Error loading delivery history.");
                alert.showAndWait();
            }
        }

        deliveryHistoryTableView.setItems(deliveryList);

        if (deliveryList.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No delivery records found.");
            alert.showAndWait();
        }
    }
}
