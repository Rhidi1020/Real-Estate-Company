package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.TransportVehicle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class TransportManagementController {

    @FXML
    private TableView<TransportVehicle> TransportManagementTableView;

    @FXML
    private TableColumn<TransportVehicle, String> VehicleIdCol;

    @FXML
    private TableColumn<TransportVehicle, String> VehicleNumberCol;

    @FXML
    private TableColumn<TransportVehicle, String> VehicleTypeCol;

    @FXML
    private TableColumn<TransportVehicle, Integer> SeatCol;

    @FXML
    private TableColumn<TransportVehicle, String> DriverCol;

    @FXML
    private TableColumn<TransportVehicle, String> StatusCol;

    @FXML
    private TextField VehicleNumberTextField;

    @FXML
    private ComboBox<String> VehicleTypeComboBox;

    @FXML
    private TextField SeatCapacityTextField;

    @FXML
    private TextField DriverNameTextField;

    @FXML
    private TextField DriverPhoneTextField;

    @FXML
    private ComboBox<String> VehicleStatusComboBox;

    private static ArrayList<TransportVehicle> vehicleList =
            new ArrayList<>();

    @FXML
    public void initialize() {

        VehicleTypeComboBox.getItems().addAll(
                "Car",
                "Microbus",
                "Van"
        );

        VehicleStatusComboBox.getItems().addAll(
                "Active",
                "Under Maintenance"
        );

        VehicleIdCol.setCellValueFactory(
                new PropertyValueFactory<>("vehicleId")
        );

        VehicleNumberCol.setCellValueFactory(
                new PropertyValueFactory<>("vehicleNumber")
        );

        VehicleTypeCol.setCellValueFactory(
                new PropertyValueFactory<>("vehicleType")
        );

        SeatCol.setCellValueFactory(
                new PropertyValueFactory<>("seatCapacity")
        );

        DriverCol.setCellValueFactory(
                new PropertyValueFactory<>("driverName")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        TransportManagementTableView
                .getItems()
                .addAll(vehicleList);
    }

    @FXML
    public void HandleAddVehicleButton(ActionEvent actionEvent) {

        String vehicleNumber =
                VehicleNumberTextField.getText();

        String vehicleType =
                VehicleTypeComboBox.getValue();

        String seatText =
                SeatCapacityTextField.getText();

        String driverName =
                DriverNameTextField.getText();

        String driverPhone =
                DriverPhoneTextField.getText();

        String status =
                VehicleStatusComboBox.getValue();

        if (vehicleNumber.isEmpty()
                || vehicleType == null
                || seatText.isEmpty()
                || driverName.isEmpty()
                || driverPhone.isEmpty()
                || status == null) {

            showMessage(
                    "Please fill all vehicle information."
            );

            return;
        }

        int seatCapacity;

        try {

            seatCapacity =
                    Integer.parseInt(seatText);

        } catch (NumberFormatException e) {

            showMessage(
                    "Seat capacity must be a number."
            );

            return;
        }

        if (seatCapacity <= 0) {

            showMessage(
                    "Seat capacity must be greater than 0."
            );

            return;
        }

        if (!driverPhone.matches("\\d{11}")) {

            showMessage(
                    "Driver phone must contain 11 digits."
            );

            return;
        }

        for (TransportVehicle vehicle : vehicleList) {

            if (vehicle.getVehicleNumber()
                    .equalsIgnoreCase(vehicleNumber)) {

                showMessage(
                        "Vehicle number already exists."
                );

                return;
            }
        }

        String vehicleId =
                "V" + (vehicleList.size() + 1);

        TransportVehicle vehicle =
                new TransportVehicle(
                        vehicleId,
                        vehicleNumber,
                        vehicleType,
                        seatCapacity,
                        driverName,
                        driverPhone,
                        status
                );

        vehicleList.add(vehicle);

        TransportManagementTableView
                .getItems()
                .add(vehicle);

        showMessage(
                "Vehicle Added Successfully."
        );

        clearFields();
    }

    @FXML
    public void HandleChangeStatusButton(
            ActionEvent actionEvent) {

        TransportVehicle selectedVehicle =
                TransportManagementTableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selectedVehicle == null) {

            showMessage(
                    "Please select a vehicle first."
            );

            return;
        }

        if (selectedVehicle.getStatus()
                .equals("Active")) {

            selectedVehicle.setStatus(
                    "Under Maintenance"
            );

        } else {

            selectedVehicle.setStatus(
                    "Active"
            );
        }

        TransportManagementTableView.refresh();

        showMessage(
                "Vehicle status updated successfully."
        );
    }

    private void clearFields() {

        VehicleNumberTextField.clear();

        VehicleTypeComboBox.setValue(null);

        SeatCapacityTextField.clear();

        DriverNameTextField.clear();

        DriverPhoneTextField.clear();

        VehicleStatusComboBox.setValue(null);
    }

    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Transport Management");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    public static ArrayList<TransportVehicle> getVehicleList() {

        return vehicleList;
    }
}