package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.SiteVisitTransport;
import com.example.realestatecompany.atika.nonuser.TransportVehicle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.text.Text;

import java.time.LocalDate;
import java.util.ArrayList;

public class ArrangeSiteVisitTransportController {

    @FXML
    private TextField CustomerNameTextField;

    @FXML
    private TextField CustomerPhoneTextField;

    @FXML
    private ComboBox<String> ProjectComboBox;

    @FXML
    private DatePicker VisitDateDatePicker;

    @FXML
    private TextField PickUpTimeTextField;

    @FXML
    private TextField PickupLocationTextField;

    @FXML
    private TextField PassengersTextField;

    @FXML
    private Text transportArrangementTableView;

    @FXML
    private TableView<SiteVisitTransport> TransportArrangementTableView;

    @FXML
    private TableColumn<SiteVisitTransport, String> ArrangementIDCol;

    @FXML
    private TableColumn<SiteVisitTransport, String> CustomerCol;

    @FXML
    private TableColumn<SiteVisitTransport, String> ProjectCol;

    @FXML
    private TableColumn<SiteVisitTransport, String> VehicleCol;

    @FXML
    private TableColumn<SiteVisitTransport, String> StatusCol;

    @FXML
    private TableColumn<SiteVisitTransport, String> DateCol;

    private static ArrayList<SiteVisitTransport> arrangementList =
            new ArrayList<>();


    @FXML
    public void initialize() {

        ProjectComboBox.getItems().addAll(
                "Green Valley",
                "Lake View"
        );

        ArrangementIDCol.setCellValueFactory(
                new PropertyValueFactory<>("arrangementId")
        );

        CustomerCol.setCellValueFactory(
                new PropertyValueFactory<>("customerId")
        );

        ProjectCol.setCellValueFactory(
                new PropertyValueFactory<>("propertyId")
        );

        DateCol.setCellValueFactory(
                new PropertyValueFactory<>("visitDate")
        );

        VehicleCol.setCellValueFactory(
                new PropertyValueFactory<>("transportId")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        TransportArrangementTableView
                .getItems()
                .addAll(arrangementList);
    }


    @FXML
    public void HandleCheckTransportAvailabilityButton(
            ActionEvent actionEvent) {

        String phone =
                CustomerPhoneTextField.getText();

        String project =
                ProjectComboBox.getValue();

        LocalDate visitDate =
                VisitDateDatePicker.getValue();

        String pickupTime =
                PickUpTimeTextField.getText();

        String pickupLocation =
                PickupLocationTextField.getText();

        String passengersText =
                PassengersTextField.getText();


        if (CustomerNameTextField.getText().isEmpty()
                || phone.isEmpty()
                || project == null
                || visitDate == null
                || pickupTime.isEmpty()
                || pickupLocation.isEmpty()
                || passengersText.isEmpty()) {

            showMessage(
                    "Please fill all required fields."
            );

            return;
        }


        if (!phone.matches("\\d{11}")) {

            showMessage(
                    "Customer phone must contain 11 digits."
            );

            return;
        }


        if (visitDate.isBefore(LocalDate.now())) {

            showMessage(
                    "Visit date cannot be in the past."
            );

            return;
        }


        int passengers;

        try {

            passengers =
                    Integer.parseInt(passengersText);

        } catch (NumberFormatException e) {

            showMessage(
                    "Passengers must be a whole number."
            );

            return;
        }


        if (passengers <= 0) {

            showMessage(
                    "Passengers must be greater than 0."
            );

            return;
        }


        TransportVehicle vehicle =
                findAvailableVehicle(
                        passengers,
                        visitDate,
                        pickupTime
                );


        if (vehicle == null) {

            showMessage(
                    "No available transport found."
            );

            return;
        }


        showMessage(
                "Transport Available\n\n" +
                        "Vehicle: " +
                        vehicle.getVehicleNumber() +
                        "\nType: " +
                        vehicle.getVehicleType() +
                        "\nDriver: " +
                        vehicle.getDriverName() +
                        "\nSeats: " +
                        vehicle.getSeatCapacity()
        );
    }


    @FXML
    public void HandleConfirmArrangementButton(
            ActionEvent actionEvent) {

        String customerName =
                CustomerNameTextField.getText();

        String phone =
                CustomerPhoneTextField.getText();

        String project =
                ProjectComboBox.getValue();

        LocalDate visitDate =
                VisitDateDatePicker.getValue();

        String pickupTime =
                PickUpTimeTextField.getText();

        String pickupLocation =
                PickupLocationTextField.getText();

        String passengersText =
                PassengersTextField.getText();


        if (customerName.isEmpty()
                || phone.isEmpty()
                || project == null
                || visitDate == null
                || pickupTime.isEmpty()
                || pickupLocation.isEmpty()
                || passengersText.isEmpty()) {

            showMessage(
                    "Please fill all required fields."
            );

            return;
        }


        if (!phone.matches("\\d{11}")) {

            showMessage(
                    "Customer phone must contain 11 digits."
            );

            return;
        }


        int passengers;

        try {

            passengers =
                    Integer.parseInt(passengersText);

        } catch (NumberFormatException e) {

            showMessage(
                    "Passengers must be a whole number."
            );

            return;
        }


        if (passengers <= 0) {

            showMessage(
                    "Passengers must be greater than 0."
            );

            return;
        }


        TransportVehicle vehicle =
                findAvailableVehicle(
                        passengers,
                        visitDate,
                        pickupTime
                );


        if (vehicle == null) {

            showMessage(
                    "No suitable transport is available."
            );

            return;
        }


        String arrangementId =
                "T" + (arrangementList.size() + 1);


        SiteVisitTransport arrangement =
                new SiteVisitTransport(
                        arrangementId,
                        customerName,
                        vehicle.getVehicleId(),
                        "R001",
                        project,
                        visitDate.toString(),
                        pickupTime,
                        pickupLocation,
                        passengers,
                        "Scheduled"
                );


        arrangementList.add(arrangement);

        TransportArrangementTableView
                .getItems()
                .add(arrangement);


        showMessage(
                "Site Visit Transport Arranged Successfully.\n\n" +
                        "Vehicle: " +
                        vehicle.getVehicleNumber() +
                        "\nDriver: " +
                        vehicle.getDriverName() +
                        "\nPickup Location: " +
                        pickupLocation +
                        "\nPickup Time: " +
                        pickupTime
        );


        clearFields();
    }


    private TransportVehicle findAvailableVehicle(
            int passengers,
            LocalDate visitDate,
            String pickupTime) {

        ArrayList<TransportVehicle> vehicleList =
                TransportManagementController
                        .getVehicleList();


        for (TransportVehicle vehicle : vehicleList) {

            if (!vehicle.getStatus()
                    .equals("Active")) {

                continue;
            }


            if (vehicle.getSeatCapacity()
                    < passengers) {

                continue;
            }


            boolean alreadyAssigned =
                    false;


            for (SiteVisitTransport arrangement
                    : arrangementList) {

                if (arrangement.getTransportId()
                        .equals(vehicle.getVehicleId())
                        && arrangement.getVisitDate()
                        .equals(visitDate.toString())
                        && arrangement.getPickupTime()
                        .equals(pickupTime)
                        && arrangement.getStatus()
                        .equals("Scheduled")) {

                    alreadyAssigned = true;
                    break;
                }
            }


            if (!alreadyAssigned) {

                return vehicle;
            }
        }


        return null;
    }


    private void clearFields() {

        CustomerNameTextField.clear();

        CustomerPhoneTextField.clear();

        ProjectComboBox.setValue(null);

        VisitDateDatePicker.setValue(null);

        PickUpTimeTextField.clear();

        PickupLocationTextField.clear();

        PassengersTextField.clear();
    }


    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(
                "Site Visit Transport"
        );

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }


    public static ArrayList<SiteVisitTransport>
    getArrangementList() {

        return arrangementList;
    }
}