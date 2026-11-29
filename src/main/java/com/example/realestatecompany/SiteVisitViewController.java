package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import com.example.realestatecompany.salesExecutive.SiteVisit;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Goal-6: Schedule customer property site visits and log visit outcomes. */
public class SiteVisitViewController
{
    @javafx.fxml.FXML
    private TextField visitIdTextField;
    @javafx.fxml.FXML
    private TextField customerNameTextField;
    @javafx.fxml.FXML
    private TextField customerPhoneTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private DatePicker visitDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> visitTimeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> visitStatusComboBox;
    @javafx.fxml.FXML
    private TextField feedbackTextField;
    @javafx.fxml.FXML
    private TableView<SiteVisit> siteVisitTableView;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> visitIdCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> customerNameCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> customerPhoneCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, LocalDate> visitDateCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> visitTimeCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> visitStatusCol;
    @javafx.fxml.FXML
    private TableColumn<SiteVisit, String> feedbackCol;

    private ArrayList<SiteVisit> visitList;

    @javafx.fxml.FXML
    public void initialize() {
        visitIdCol.setCellValueFactory(new PropertyValueFactory<>("visitId"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        customerPhoneCol.setCellValueFactory(new PropertyValueFactory<>("customerPhone"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        visitDateCol.setCellValueFactory(new PropertyValueFactory<>("visitDate"));
        visitTimeCol.setCellValueFactory(new PropertyValueFactory<>("visitTime"));
        visitStatusCol.setCellValueFactory(new PropertyValueFactory<>("visitStatus"));
        feedbackCol.setCellValueFactory(new PropertyValueFactory<>("feedback"));

        visitTimeComboBox.getItems().addAll("10:00 AM", "11:00 AM", "12:00 PM", "2:00 PM", "3:00 PM", "4:00 PM", "5:00 PM");
        visitStatusComboBox.getItems().addAll("Completed - Interested", "Completed - Not Interested", "Rescheduled", "Cancelled", "No-Show");

        ArrayList<PropertyListing> properties = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        for (PropertyListing p : properties) {
            if (!p.getAvailabilityStatus().equals("Sold")) propertyIdComboBox.getItems().add(p.getPropertyId());
        }

        visitList = FileManager.loadList(FileManager.SITE_VISITS_FILE);
        siteVisitTableView.getItems().setAll(visitList);
    }

    @javafx.fxml.FXML
    public void handleScheduleVisitButton() {
        String id = visitIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(customerNameTextField.getText()) || ViewUtil.isEmpty(customerPhoneTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Visit ID, Customer Name and Phone are required.");
            return;
        }
        if (!ViewUtil.isValidPhone(customerPhoneTextField.getText())) {
            ViewUtil.showError("Invalid Phone", "Phone must be 11 digits and start with 01.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || visitTimeComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select a property and a visit time.");
            return;
        }
        LocalDate date = visitDatePicker.getValue();
        if (date == null) {
            ViewUtil.showError("Missing Date", "Please pick a visit date.");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "A site visit cannot be scheduled in the past.");
            return;
        }
        for (SiteVisit v : visitList) {
            if (v.getVisitId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A visit with ID " + id + " already exists.");
                return;
            }
            if (v.getPropertyId().equals(propertyIdComboBox.getValue()) && v.getVisitDate().equals(date)
                    && v.getVisitTime().equals(visitTimeComboBox.getValue()) && v.getVisitStatus().equals("Scheduled")) {
                ViewUtil.showError("Time Slot Taken", "Property " + v.getPropertyId() + " already has a visit at this date and time.");
                return;
            }
        }
        String time = visitTimeComboBox.getValue();
        visitList.add(new SiteVisit(customerNameTextField.getText().trim(), customerPhoneTextField.getText().trim(), "N/A",
                propertyIdComboBox.getValue(), date, id, "Scheduled", time));
        saveAndRefresh();
        visitIdTextField.clear();
        customerNameTextField.clear();
        customerPhoneTextField.clear();
        propertyIdComboBox.setValue(null);
        visitDatePicker.setValue(null);
        visitTimeComboBox.setValue(null);
        ViewUtil.showInfo("Visit Scheduled", "Site visit " + id + " scheduled on " + date + " at " + time + ".");
    }

    @javafx.fxml.FXML
    public void handleLogOutcomeButton() {
        SiteVisit selected = siteVisitTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a visit from the table.");
            return;
        }
        if (visitStatusComboBox.getValue() == null) {
            ViewUtil.showError("No Outcome", "Please select the visit outcome.");
            return;
        }
        if (ViewUtil.isEmpty(feedbackTextField.getText())) {
            ViewUtil.showError("Missing Feedback", "Please enter the customer's feedback or a note.");
            return;
        }
        if (visitStatusComboBox.getValue().startsWith("Completed") && selected.getVisitDate().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Outcome", "A visit scheduled for a future date cannot be marked as completed yet.");
            return;
        }
        selected.setVisitStatus(visitStatusComboBox.getValue());
        selected.setFeedback(feedbackTextField.getText().trim());
        saveAndRefresh();
        feedbackTextField.clear();
        visitStatusComboBox.setValue(null);
        ViewUtil.showInfo("Outcome Logged", "Visit " + selected.getVisitId() + " marked as \"" + selected.getVisitStatus() + "\".");
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        SiteVisit selected = siteVisitTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a visit to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Visit", "Delete site visit " + selected.getVisitId() + "?")) {
            visitList.remove(selected);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.SITE_VISITS_FILE, visitList);
        siteVisitTableView.getItems().setAll(visitList);
        siteVisitTableView.refresh();
    }
}
