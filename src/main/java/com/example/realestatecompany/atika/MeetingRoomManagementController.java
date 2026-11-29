package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.MeetingRoom;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class MeetingRoomManagementController {

    @FXML
    private ComboBox<String> SearchRoomNameComboBox;

    @FXML
    private Label AddTextLabel;

    @FXML
    private TextField LocationTextField;

    @FXML
    private TableColumn<MeetingRoom, String> StatusCol;

    @FXML
    private ComboBox<String> RoomStatusComboBox;

    @FXML
    private TextField CapacityTextField;

    @FXML
    private TableColumn<MeetingRoom, Integer> CapacityCol;

    @FXML
    private TableColumn<MeetingRoom, String> NameCol;

    @FXML
    private TextField RoomNumberTextField;

    @FXML
    private ComboBox<String> RoomNameComboBox;

    @FXML
    private TableColumn<MeetingRoom, String> NumberCol;

    @FXML
    private TableColumn<MeetingRoom, String> RoomIdCol;

    @FXML
    private TableColumn<MeetingRoom, String> LocationCol;

    @FXML
    private TableView<MeetingRoom> MeetingRoomTableView;

    private static ArrayList<MeetingRoom> roomList =
            new ArrayList<>();

    @FXML
    public void initialize() {

        RoomNameComboBox.getItems().addAll(
                "Conference Room",
                "Meeting Room A",
                "Meeting Room B"
        );

        RoomStatusComboBox.getItems().addAll(
                "Available",
                "Under Maintenance"
        );

        SearchRoomNameComboBox.getItems().addAll(
                "Conference Room",
                "Meeting Room A",
                "Meeting Room B"
        );

        RoomIdCol.setCellValueFactory(
                new PropertyValueFactory<>("roomId")
        );

        NameCol.setCellValueFactory(
                new PropertyValueFactory<>("roomName")
        );

        NumberCol.setCellValueFactory(
                new PropertyValueFactory<>("roomNumber")
        );

        CapacityCol.setCellValueFactory(
                new PropertyValueFactory<>("capacity")
        );

        LocationCol.setCellValueFactory(
                new PropertyValueFactory<>("location")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        MeetingRoomTableView
                .getItems()
                .addAll(roomList);
    }

    @FXML
    public void HandleAddMeetingRoomButton(ActionEvent actionEvent) {

        String roomName =
                RoomNameComboBox.getValue();

        String roomNumber =
                RoomNumberTextField.getText();

        String capacityText =
                CapacityTextField.getText();

        String location =
                LocationTextField.getText();

        String status =
                RoomStatusComboBox.getValue();

        if (roomName == null ||
                roomNumber.isEmpty() ||
                capacityText.isEmpty() ||
                location.isEmpty() ||
                status == null) {

            showMessage("Please fill all room information.");
            return;
        }

        int capacity;

        try {

            capacity = Integer.parseInt(capacityText);

        } catch (NumberFormatException e) {

            showMessage("Capacity must be a number.");
            return;
        }

        if (capacity <= 0) {

            showMessage("Capacity must be greater than 0.");
            return;
        }

        for (MeetingRoom room : roomList) {

            if (room.getRoomNumber().equals(roomNumber)) {

                showMessage("Room number already exists.");
                return;
            }
        }

        String roomId =
                "R" + (roomList.size() + 1);

        MeetingRoom room =
                new MeetingRoom(
                        roomId,
                        roomName,
                        roomNumber,
                        capacity,
                        location,
                        status
                );

        roomList.add(room);

        MeetingRoomTableView
                .getItems()
                .add(room);

        AddTextLabel.setText(
                "Meeting Room Added Successfully"
        );

        clearFields();
    }

    @FXML
    public void HandleRoomSearchButton(ActionEvent actionEvent) {

        String selectedRoom =
                SearchRoomNameComboBox.getValue();

        MeetingRoomTableView
                .getItems()
                .clear();

        if (selectedRoom == null) {

            MeetingRoomTableView
                    .getItems()
                    .addAll(roomList);

            return;
        }

        for (MeetingRoom room : roomList) {

            if (room.getRoomName()
                    .equals(selectedRoom)) {

                MeetingRoomTableView
                        .getItems()
                        .add(room);
            }
        }

        if (MeetingRoomTableView
                .getItems()
                .isEmpty()) {

            showMessage("No meeting room found.");
        }
    }

    @FXML
    public void HandleChangeStatusButton(ActionEvent actionEvent) {

        MeetingRoom selectedRoom =
                MeetingRoomTableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selectedRoom == null) {

            showMessage("Please select a room first.");
            return;
        }

        if (selectedRoom.getStatus()
                .equals("Available")) {

            selectedRoom.setStatus(
                    "Under Maintenance"
            );

        } else {

            selectedRoom.setStatus(
                    "Available"
            );
        }

        MeetingRoomTableView.refresh();

        AddTextLabel.setText(
                "Room status updated successfully."
        );
    }

    @FXML
    public void HandleViewDetailsButton(ActionEvent actionEvent) {

        MeetingRoom selectedRoom =
                MeetingRoomTableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selectedRoom == null) {

            showMessage("Please select a room first.");
            return;
        }

        String details =
                "Room ID: " +
                        selectedRoom.getRoomId() +

                        "\nRoom Name: " +
                        selectedRoom.getRoomName() +

                        "\nRoom Number: " +
                        selectedRoom.getRoomNumber() +

                        "\nCapacity: " +
                        selectedRoom.getCapacity() +

                        "\nLocation: " +
                        selectedRoom.getLocation() +

                        "\nStatus: " +
                        selectedRoom.getStatus();

        showMessage(details);
    }

    private void clearFields() {

        RoomNameComboBox.setValue(null);

        RoomNumberTextField.clear();

        CapacityTextField.clear();

        LocationTextField.clear();

        RoomStatusComboBox.setValue(null);
    }

    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Meeting Room");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    public static ArrayList<MeetingRoom> getRoomList() {
        return roomList;
    }
}