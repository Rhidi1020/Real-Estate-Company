package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.model.ServiceRecordGenerator;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.time.LocalDate;

public class ServiceRecordGeneratorController {
    @javafx.fxml.FXML
    private ComboBox<String> recordTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, Integer> clientIdColumn;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, Integer> caseIdColumn;
    @javafx.fxml.FXML
    private DatePicker endDatePicker;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, String> statusColumn;
    @javafx.fxml.FXML
    private DatePicker startDatePicker;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, Integer> recordIdColumn;
    @javafx.fxml.FXML
    private TableView<ServiceRecordGenerator> serviceRecordsTableView;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, String> recordTypeColumn;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, LocalDate> dateColumn;
    @javafx.fxml.FXML
    private TableColumn<ServiceRecordGenerator, Integer> complaintIdColumn;

    @javafx.fxml.FXML
    public void filterRecordsButton() {
    }

    @javafx.fxml.FXML
    public void generateRecordsButton() {
    }
}
