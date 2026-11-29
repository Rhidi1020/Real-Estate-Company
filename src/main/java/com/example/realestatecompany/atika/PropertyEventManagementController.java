package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.PropertyEvent;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class PropertyEventManagementController {

    @FXML
    private TextField EventNameTextField;

    @FXML
    private TextField EndTimeTextField;

    @FXML
    private TextField VenueTextField;

    @FXML
    private TextField MaxAttendeesTextField;

    @FXML
    private TextField ProjectTextField;

    @FXML
    private TextField StartTimeTextField;

    @FXML
    private ComboBox<String> EventTypeComboBox;

    @FXML
    private DatePicker DateEventDatePicker;

    @FXML
    private TextArea DescriptionTextArea;

    @FXML
    private TableView<PropertyEvent> PropertyEventManagementTableView;

    @FXML
    private TableColumn<PropertyEvent, String> EventIDCol;

    @FXML
    private TableColumn<PropertyEvent, String> EventCol;

    @FXML
    private TableColumn<PropertyEvent, String> ProjectCol;

    @FXML
    private TableColumn<PropertyEvent, String> DateCol;

    @FXML
    private TableColumn<PropertyEvent, String> VenueCol;

    @FXML
    private TableColumn<PropertyEvent, String> StatusCol;

    private static ArrayList<PropertyEvent> eventList =
            new ArrayList<>();


    @FXML
    public void initialize() {

        EventTypeComboBox.getItems().addAll(
                "Open House",
                "Property Fair",
                "Investment Seminar",
                "Customer Event"
        );

        EventIDCol.setCellValueFactory(
                new PropertyValueFactory<>("eventId")
        );

        EventCol.setCellValueFactory(
                new PropertyValueFactory<>("eventName")
        );

        ProjectCol.setCellValueFactory(
                new PropertyValueFactory<>("propertyId")
        );

        DateCol.setCellValueFactory(
                new PropertyValueFactory<>("eventDate")
        );

        VenueCol.setCellValueFactory(
                new PropertyValueFactory<>("venue")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        PropertyEventManagementTableView
                .getItems()
                .addAll(eventList);
    }


    @FXML
    public void HandleCreateEventButton(
            ActionEvent actionEvent) {

        String eventName =
                EventNameTextField.getText();

        String eventType =
                EventTypeComboBox.getValue();

        String project =
                ProjectTextField.getText();

        LocalDate eventDate =
                DateEventDatePicker.getValue();

        String startTime =
                StartTimeTextField.getText();

        String endTime =
                EndTimeTextField.getText();

        String venue =
                VenueTextField.getText();

        String maxAttendeesText =
                MaxAttendeesTextField.getText();

        String description =
                DescriptionTextArea.getText();


        if (eventName.isEmpty()
                || eventType == null
                || project.isEmpty()
                || eventDate == null
                || startTime.isEmpty()
                || endTime.isEmpty()
                || venue.isEmpty()
                || maxAttendeesText.isEmpty()
                || description.isEmpty()) {

            showMessage(
                    "Please fill all event information."
            );

            return;
        }


        if (eventDate.isBefore(LocalDate.now())) {

            showMessage(
                    "Event date cannot be in the past."
            );

            return;
        }


        int maxAttendees;

        try {

            maxAttendees =
                    Integer.parseInt(
                            maxAttendeesText
                    );

        } catch (NumberFormatException e) {

            showMessage(
                    "Maximum attendees must be a number."
            );

            return;
        }


        if (maxAttendees <= 0) {

            showMessage(
                    "Maximum attendees must be greater than 0."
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


        String eventId =
                "E" + (eventList.size() + 1);


        PropertyEvent event =
                new PropertyEvent(
                        eventId,
                        eventName,
                        eventType,
                        project,
                        eventDate.toString(),
                        startTime,
                        endTime,
                        venue,
                        maxAttendees,
                        description,
                        "Upcoming"
                );


        eventList.add(event);

        PropertyEventManagementTableView
                .getItems()
                .add(event);


        showMessage(
                "Property Event Created Successfully."
        );

        clearFields();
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


    private int convertTimeToMinutes(
            String time) {

        String[] parts =
                time.split(":");

        int hour =
                Integer.parseInt(parts[0]);

        int minute =
                Integer.parseInt(parts[1]);

        return hour * 60 + minute;
    }


    private void clearFields() {

        EventNameTextField.clear();

        EventTypeComboBox.setValue(null);

        ProjectTextField.clear();

        DateEventDatePicker.setValue(null);

        StartTimeTextField.clear();

        EndTimeTextField.clear();

        VenueTextField.clear();

        MaxAttendeesTextField.clear();

        DescriptionTextArea.clear();
    }


    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(
                "Property Event Management"
        );

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }


    public static ArrayList<PropertyEvent>
    getEventList() {

        return eventList;
    }
}