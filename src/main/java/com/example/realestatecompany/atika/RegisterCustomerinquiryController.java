package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.Customer;
import com.example.realestatecompany.atika.nonuser.CustomerInquiry;
import com.example.realestatecompany.atika.nonuser.PropertyProject;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class RegisterCustomerinquiryController {

    @FXML
    private TextField customerNameTextField;

    @FXML
    private TextField phoneNumberTextField;

    @FXML
    private TextField EmailTextField;

    @FXML
    private TextField budgetTextField;

    @FXML
    private TextField inquiryNotesField;

    @FXML
    private ComboBox<String> sourceComboBox;

    @FXML
    private ComboBox<String> projectComboBox;

    @FXML
    private ComboBox<String> propertyTypeComboBox;

    @FXML
    private TableView<CustomerInquiry> InquiryTableView;

    @FXML
    private TableColumn<CustomerInquiry, String> InquiryIDCol;

    @FXML
    private TableColumn<CustomerInquiry, String> CustomerCol;

    @FXML
    private TableColumn<CustomerInquiry, String> SourceCol;

    @FXML
    private TableColumn<CustomerInquiry, String> ProjectCol;

    @FXML
    private TableColumn<CustomerInquiry, String> TimeCol;

    @FXML
    private TableColumn<CustomerInquiry, String> StatusCol;

    private ArrayList<Customer> customerList = new ArrayList<>();

    private ArrayList<CustomerInquiry> inquiryList = new ArrayList<>();

    private ArrayList<PropertyProject> projectList = new ArrayList<>();

    @FXML
    public void initialize() {

        sourceComboBox.getItems().addAll(
                "Walk-in",
                "Phone"
        );

        propertyTypeComboBox.getItems().addAll(
                "Apartment",
                "Land",
                "Commercial"
        );

        PropertyProject project1 = new PropertyProject(
                "P001",
                "Green Valley",
                "Dhaka",
                "Apartment",
                5000000,
                "Available",
                1000000,
                10
        );

        PropertyProject project2 = new PropertyProject(
                "P002",
                "Lake View",
                "Uttara",
                "Apartment",
                7000000,
                "Available",
                1500000,
                12
        );

        projectList.add(project1);
        projectList.add(project2);

        for (PropertyProject project : projectList) {
            projectComboBox.getItems().add(
                    project.getProjectName()
            );
        }

        InquiryIDCol.setCellValueFactory(
                new PropertyValueFactory<>("inquiryId")
        );

        CustomerCol.setCellValueFactory(
                new PropertyValueFactory<>("customerId")
        );

        SourceCol.setCellValueFactory(
                new PropertyValueFactory<>("source")
        );

        ProjectCol.setCellValueFactory(
                new PropertyValueFactory<>("propertyId")
        );

        TimeCol.setCellValueFactory(
                new PropertyValueFactory<>("inquiryTime")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );
    }

    @FXML
    public void handleRegisterInquiryButton(ActionEvent event) {

        String name = customerNameTextField.getText();
        String phone = phoneNumberTextField.getText();
        String email = EmailTextField.getText();
        String source = sourceComboBox.getValue();
        String selectedProject = projectComboBox.getValue();
        String propertyType = propertyTypeComboBox.getValue();
        String budget = budgetTextField.getText();
        String notes = inquiryNotesField.getText();

        if (name.isEmpty()
                || phone.isEmpty()
                || source == null
                || selectedProject == null
                || propertyType == null
                || notes.isEmpty()) {

            showMessage("Please fill all required fields.");
            return;
        }

        if (!phone.matches("\\d{11}")) {

            showMessage("Phone number must contain 11 digits.");
            return;
        }

        PropertyProject selectedProjectObject = null;

        for (PropertyProject project : projectList) {

            if (project.getProjectName().equals(selectedProject)) {
                selectedProjectObject = project;
                break;
            }
        }

        if (selectedProjectObject == null) {

            showMessage("Selected project was not found.");
            return;
        }

        String customerId =
                "C" + (customerList.size() + 1);

        String inquiryId =
                "INQ" + (inquiryList.size() + 1);

        String inquiryTime = LocalTime.now()
                .format(DateTimeFormatter.ofPattern("HH:mm"));

        Customer customer = new Customer(
                customerId,
                name,
                phone,
                email,
                ""
        );

        CustomerInquiry inquiry = new CustomerInquiry(
                inquiryId,
                customerId,
                "R001",
                selectedProjectObject.getPropertyId(),
                source,
                propertyType,
                budget,
                notes,
                "New",
                inquiryTime
        );

        customerList.add(customer);

        inquiryList.add(inquiry);

        InquiryTableView.getItems().add(inquiry);

        showMessage(
                "Customer Inquiry Registered Successfully."
        );

        clearFields();
    }

    @FXML
    public void handleClearButton(ActionEvent event) {

        clearFields();
    }

    private void clearFields() {

        customerNameTextField.clear();

        phoneNumberTextField.clear();

        EmailTextField.clear();

        budgetTextField.clear();

        inquiryNotesField.clear();

        sourceComboBox.setValue(null);

        projectComboBox.setValue(null);

        propertyTypeComboBox.setValue(null);
    }

    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Customer Inquiry");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}