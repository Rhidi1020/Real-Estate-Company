package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;

/** Goal-5: Manage property listings along with pricing and descriptions. */
public class PropertyListingViewController
{
    @javafx.fxml.FXML
    private TextField propertyIdTextField;
    @javafx.fxml.FXML
    private TextField propertyNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyTypeComboBox;
    @javafx.fxml.FXML
    private TextField locationTextField;
    @javafx.fxml.FXML
    private TextField priceTextField;
    @javafx.fxml.FXML
    private TextField areaSqFtTextField;
    @javafx.fxml.FXML
    private ComboBox<String> availabilityStatusComboBox;
    @javafx.fxml.FXML
    private TextField propertyDescriptionTextField;
    @javafx.fxml.FXML
    private TableView<PropertyListing> propertyListingTableView;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyNameCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyTypeCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> locationCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, Double> priceCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, Double> areaSqFtCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> availabilityStatusCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyDescriptionCol;

    private ArrayList<PropertyListing> propertyList;

    @javafx.fxml.FXML
    public void initialize() {
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        propertyNameCol.setCellValueFactory(new PropertyValueFactory<>("propertyName"));
        propertyTypeCol.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        areaSqFtCol.setCellValueFactory(new PropertyValueFactory<>("areaSqFt"));
        availabilityStatusCol.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));
        propertyDescriptionCol.setCellValueFactory(new PropertyValueFactory<>("propertyDescription"));

        propertyTypeComboBox.getItems().addAll("Apartment", "Duplex", "Penthouse", "Commercial Space", "Land Plot");
        availabilityStatusComboBox.getItems().addAll("Available", "Booked", "Sold");

        propertyList = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        propertyListingTableView.getItems().setAll(propertyList);
    }

    @javafx.fxml.FXML
    public void handleAddListingButton() {
        String id = propertyIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id)) {
            ViewUtil.showError("Missing Field", "Property ID cannot be empty.");
            return;
        }
        for (PropertyListing p : propertyList) {
            if (p.getPropertyId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A property with ID " + id + " already exists.");
                return;
            }
        }
        double[] priceArea = validateForm();
        if (priceArea == null) return;

        propertyList.add(new PropertyListing(priceArea[1], availabilityStatusComboBox.getValue(), locationTextField.getText().trim(),
                priceArea[0], propertyDescriptionTextField.getText().trim(), id, propertyNameTextField.getText().trim(),
                propertyTypeComboBox.getValue()));
        saveAndRefresh();
        handleClearButton();
        ViewUtil.showInfo("Listing Added", "Property " + id + " has been listed.");
    }

    @javafx.fxml.FXML
    public void handleUpdateListingButton() {
        PropertyListing selected = propertyListingTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a listing from the table to update.");
            return;
        }
        double[] priceArea = validateForm();
        if (priceArea == null) return;

        selected.setPropertyName(propertyNameTextField.getText().trim());
        selected.setPropertyType(propertyTypeComboBox.getValue());
        selected.setLocation(locationTextField.getText().trim());
        selected.setPrice(priceArea[0]);
        selected.setAreaSqFt(priceArea[1]);
        selected.setAvailabilityStatus(availabilityStatusComboBox.getValue());
        selected.setPropertyDescription(propertyDescriptionTextField.getText().trim());
        saveAndRefresh();
        ViewUtil.showInfo("Listing Updated", "Property " + selected.getPropertyId() + " updated.");
    }

    @javafx.fxml.FXML
    public void handleDeleteListingButton() {
        PropertyListing selected = propertyListingTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select a listing to delete.");
            return;
        }
        if (selected.getAvailabilityStatus().equals("Sold")) {
            ViewUtil.showError("Cannot Delete", "A sold property is linked to a sale record and cannot be deleted.");
            return;
        }
        if (ViewUtil.confirm("Delete Listing", "Delete property " + selected.getPropertyId() + "?")) {
            propertyList.remove(selected);
            saveAndRefresh();
            handleClearButton();
        }
    }

    @javafx.fxml.FXML
    public void handleClearButton() {
        propertyIdTextField.clear();
        propertyNameTextField.clear();
        locationTextField.clear();
        priceTextField.clear();
        areaSqFtTextField.clear();
        propertyDescriptionTextField.clear();
        propertyTypeComboBox.setValue(null);
        availabilityStatusComboBox.setValue(null);
        propertyIdTextField.setEditable(true);
    }

    @javafx.fxml.FXML
    public void handleTableClick(MouseEvent event) {
        PropertyListing s = propertyListingTableView.getSelectionModel().getSelectedItem();
        if (s == null) return;
        propertyIdTextField.setText(s.getPropertyId());
        propertyIdTextField.setEditable(false);
        propertyNameTextField.setText(s.getPropertyName());
        propertyTypeComboBox.setValue(s.getPropertyType());
        locationTextField.setText(s.getLocation());
        priceTextField.setText(String.valueOf(s.getPrice()));
        areaSqFtTextField.setText(String.valueOf(s.getAreaSqFt()));
        availabilityStatusComboBox.setValue(s.getAvailabilityStatus());
        propertyDescriptionTextField.setText(s.getPropertyDescription());
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    /** Returns {price, area} if all fields are valid, otherwise shows an alert and returns null. */
    private double[] validateForm() {
        if (ViewUtil.isEmpty(propertyNameTextField.getText()) || ViewUtil.isEmpty(locationTextField.getText())
                || ViewUtil.isEmpty(priceTextField.getText()) || ViewUtil.isEmpty(areaSqFtTextField.getText())
                || ViewUtil.isEmpty(propertyDescriptionTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Name, Location, Price, Area and Description are required.");
            return null;
        }
        if (propertyTypeComboBox.getValue() == null || availabilityStatusComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select the property type and availability status.");
            return null;
        }
        double price, area;
        try {
            price = Double.parseDouble(priceTextField.getText().trim());
            area = Double.parseDouble(areaSqFtTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Number", "Price and Area (sq ft) must be numbers.");
            return null;
        }
        if (price <= 0 || area <= 0) {
            ViewUtil.showError("Invalid Number", "Price and Area must be greater than 0.");
            return null;
        }
        return new double[]{price, area};
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.PROPERTY_LISTINGS_FILE, propertyList);
        propertyListingTableView.getItems().setAll(propertyList);
        propertyListingTableView.refresh();
    }
}
