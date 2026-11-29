package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.MeetingRoomBooking;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class CancelMeetingRoomBookingController {

    @FXML
    private TableColumn<MeetingRoomBooking, String> RoomCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> StatusCol;

    @FXML
    private DatePicker BookingDateDatePicker;

    @FXML
    private TextArea CancelReasonTextArea;

    @FXML
    private TableView<MeetingRoomBooking> CancelMeetingRoomTableView;

    @FXML
    private TableColumn<MeetingRoomBooking, String> StartTimeCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> EndTimeCol;

    @FXML
    private Button HandleSearchRoomButton;

    @FXML
    private TextField BookingIdTextField;

    @FXML
    private TableColumn<MeetingRoomBooking, String> BookingIdCol;

    @FXML
    private TableColumn<MeetingRoomBooking, String> DateCol;

    private ArrayList<MeetingRoomBooking> bookingList;


    @FXML
    public void initialize() {

        bookingList = MeetingRoomBookingController.getBookingList();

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

        showActiveBookings();
    }


    private void showActiveBookings() {

        CancelMeetingRoomTableView
                .getItems()
                .clear();

        for (MeetingRoomBooking booking : bookingList) {

            if (booking.getStatus().equals("Booked")) {

                CancelMeetingRoomTableView
                        .getItems()
                        .add(booking);
            }
        }
    }


    @FXML
    public void HandleSearchRoomButton(ActionEvent actionEvent) {

        String bookingId =
                BookingIdTextField.getText();

        String bookingDate =
                BookingDateDatePicker.getValue() == null
                        ? ""
                        : BookingDateDatePicker
                        .getValue()
                        .toString();

        CancelMeetingRoomTableView
                .getItems()
                .clear();


        for (MeetingRoomBooking booking : bookingList) {

            if (!booking.getStatus().equals("Booked")) {
                continue;
            }

            boolean idMatches =
                    !bookingId.isEmpty()
                            && booking.getBookingId()
                            .equalsIgnoreCase(bookingId);

            boolean dateMatches =
                    !bookingDate.isEmpty()
                            && booking.getBookingDate()
                            .equals(bookingDate);

            if (idMatches || dateMatches) {

                CancelMeetingRoomTableView
                        .getItems()
                        .add(booking);
            }
        }


        if (CancelMeetingRoomTableView
                .getItems()
                .isEmpty()) {

            showMessage("No booking found.");
        }
    }


    @FXML
    public void HandleConfirmCancellationButton(ActionEvent actionEvent) {

        MeetingRoomBooking selectedBooking =
                CancelMeetingRoomTableView
                        .getSelectionModel()
                        .getSelectedItem();

        String reason =
                CancelReasonTextArea.getText();


        if (selectedBooking == null) {

            showMessage(
                    "Please select a booking first."
            );

            return;
        }


        if (reason.isEmpty()) {

            showMessage(
                    "Please enter a cancellation reason."
            );

            return;
        }


        if (selectedBooking.getStatus()
                .equals("Cancelled")) {

            showMessage(
                    "This booking is already cancelled."
            );

            return;
        }


        selectedBooking.setStatus("Cancelled");

        CancelMeetingRoomTableView
                .getItems()
                .remove(selectedBooking);

        showMessage(
                "Booking Cancelled Successfully."
        );

        CancelReasonTextArea.clear();
        BookingIdTextField.clear();
        BookingDateDatePicker.setValue(null);
    }


    @FXML
    public void HandleBackButton(ActionEvent actionEvent) {

        try {

            javafx.fxml.FXMLLoader loader =
                    new javafx.fxml.FXMLLoader(
                            getClass().getResource(
                                    "/com/example/realestatecompany/Atika/" +
                                            "ReceiptionistDashboardView.fxml"
                            )
                    );

            javafx.scene.Parent root =
                    loader.load();

            javafx.stage.Stage stage =
                    (javafx.stage.Stage)
                            ((javafx.scene.Node) actionEvent
                                    .getSource())
                                    .getScene()
                                    .getWindow();

            stage.setScene(
                    new javafx.scene.Scene(root)
            );

            stage.show();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Cancel Booking");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}