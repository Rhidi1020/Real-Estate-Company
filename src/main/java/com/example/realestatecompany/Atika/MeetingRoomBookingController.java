package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.MeetingRoom;
import com.example.realestatecompany.Atika.nonuser.MeetingRoomBooking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class MeetingRoomBookingController {

    @FXML
    private TextField StartTimeTextField;

    @FXML
    private TextField EndTimeTextField;

    @FXML
    private TextField BookedForTextField;

    @FXML
    private TextField PurposeTextField;

    @FXML
    private TextField AttendeesTextField;

    @FXML
    private ComboBox<String> BookRoomComboBox;

    @FXML
    private ComboBox<String> SearchBookRoomComboBox;

    @FXML
    private DatePicker BookingDateDatePicker;

    @FXML
    private TableView<MeetingRoomBooking> BookMeetingRoomTableView;

    @FXML
    private TableColumn<MeetingRoomBooking, String> BookingIdCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> RoomCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> DateCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> StartTimeCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> EndTimeCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> StatusCol;

    @FXML
    private CheckBox IsBookedCheckBox;

    @FXML
    private CheckBox SearchIsBookedCheckBox;

    private static ArrayList<MeetingRoomBooking> bookingList =
            new ArrayList<>();

    @FXML
    public void initialize() {

        ArrayList<MeetingRoom> roomList =
                MeetingRoomManagementController.getRoomList();

        for (MeetingRoom room : roomList) {

            if (room.getStatus().equals("Available")) {

                String roomInfo =
                        room.getRoomName()
                                + " - "
                                + room.getRoomNumber()
                                + " - "
                                + room.getCapacity();

                BookRoomComboBox.getItems().add(roomInfo);

                SearchBookRoomComboBox
                        .getItems()
                        .add(roomInfo);
            }
        }

        BookingIdCol.setCellValueFactory(
                new PropertyValueFactory<>("bookingId")
        );

        RoomCol.setCellValueFactory(
                new PropertyValueFactory<>("roomId")
        );

        DateCol.setCellValueFactory(
                new PropertyValueFactory<>("bookingDate")
        );

        StartTimeCol.setCellValueFactory(
                new PropertyValueFactory<>("startTime")
        );

        EndTimeCol.setCellValueFactory(
                new PropertyValueFactory<>("endTime")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        BookMeetingRoomTableView
                .getItems()
                .addAll(bookingList);
    }

    @FXML
    public void HandleconfirmBookingButton(ActionEvent actionEvent) {

        String selectedRoom =
                BookRoomComboBox.getValue();

        LocalDate bookingDate =
                BookingDateDatePicker.getValue();

        String startTime =
                StartTimeTextField.getText();

        String endTime =
                EndTimeTextField.getText();

        String bookedFor =
                BookedForTextField.getText();

        String purpose =
                PurposeTextField.getText();

        String attendeesText =
                AttendeesTextField.getText();

        if (selectedRoom == null
                || bookingDate == null
                || startTime.isEmpty()
                || endTime.isEmpty()
                || bookedFor.isEmpty()
                || purpose.isEmpty()
                || attendeesText.isEmpty()) {

            showMessage(
                    "Please fill all booking information."
            );

            return;
        }

        if (bookingDate.isBefore(LocalDate.now())) {

            showMessage(
                    "Booking date cannot be in the past."
            );

            return;
        }

        int attendees;

        try {

            attendees = Integer.parseInt(attendeesText);

        } catch (NumberFormatException e) {

            showMessage(
                    "Attendees must be a whole number."
            );

            return;
        }

        if (attendees <= 0) {

            showMessage(
                    "Attendees must be greater than 0."
            );

            return;
        }

        if (!isEndTimeAfterStartTime(
                startTime,
                endTime)) {

            showMessage(
                    "End time must be after start time."
            );

            return;
        }

        MeetingRoom selectedRoomObject =
                findRoom(selectedRoom);

        if (selectedRoomObject == null) {

            showMessage(
                    "Selected room was not found."
            );

            return;
        }

        if (attendees >
                selectedRoomObject.getCapacity()) {

            showMessage(
                    "Attendees exceed room capacity."
            );

            return;
        }

        String bookingId =
                "B" + (bookingList.size() + 1);

        MeetingRoomBooking booking =
                new MeetingRoomBooking(
                        bookingId,
                        selectedRoomObject.getRoomId(),
                        "R001",
                        bookingDate.toString(),
                        startTime,
                        endTime,
                        bookedFor,
                        purpose,
                        attendees,
                        "Booked"
                );

        bookingList.add(booking);

        BookMeetingRoomTableView
                .getItems()
                .add(booking);

        showMessage(
                "Meeting Room Booked Successfully.\n"
                        + "Booking ID: "
                        + bookingId
        );

        clearFields();
    }

    @FXML
    public void HandleSearchBookMeetingRoomButton(
            ActionEvent actionEvent) {

        String selectedRoom =
                SearchBookRoomComboBox.getValue();

        BookMeetingRoomTableView
                .getItems()
                .clear();

        if (selectedRoom == null) {

            BookMeetingRoomTableView
                    .getItems()
                    .addAll(bookingList);

            return;
        }

        MeetingRoom room =
                findRoom(selectedRoom);

        if (room == null) {

            showMessage("Room not found.");

            return;
        }

        for (MeetingRoomBooking booking : bookingList) {

            if (booking.getRoomId()
                    .equals(room.getRoomId())) {

                BookMeetingRoomTableView
                        .getItems()
                        .add(booking);
            }
        }

        if (BookMeetingRoomTableView
                .getItems()
                .isEmpty()) {

            showMessage(
                    "No meeting room booking found."
            );
        }
    }

    private MeetingRoom findRoom(String roomInfo) {

        ArrayList<MeetingRoom> roomList =
                MeetingRoomManagementController
                        .getRoomList();

        for (MeetingRoom room : roomList) {

            String information =
                    room.getRoomName()
                            + " - "
                            + room.getRoomNumber()
                            + " - "
                            + room.getCapacity();

            if (information.equals(roomInfo)) {

                return room;
            }
        }

        return null;
    }

    private boolean isEndTimeAfterStartTime(
            String startTime,
            String endTime) {

        try {

            int start =
                    convertTimeToMinutes(startTime);

            int end =
                    convertTimeToMinutes(endTime);

            return end > start;

        } catch (Exception e) {

            return false;
        }
    }

    private int convertTimeToMinutes(String time) {

        String[] parts =
                time.split(":");

        int hour =
                Integer.parseInt(parts[0]);

        int minute =
                Integer.parseInt(parts[1]);

        return hour * 60 + minute;
    }

    private void clearFields() {

        BookRoomComboBox.setValue(null);

        BookingDateDatePicker.setValue(null);

        StartTimeTextField.clear();

        EndTimeTextField.clear();

        BookedForTextField.clear();

        PurposeTextField.clear();

        AttendeesTextField.clear();
    }

    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Meeting Room Booking");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    public static ArrayList<MeetingRoomBooking>
    getBookingList() {

        return bookingList;
    }
}