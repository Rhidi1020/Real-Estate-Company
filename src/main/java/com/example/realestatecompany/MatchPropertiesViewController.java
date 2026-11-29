package com.example.realestatecompany;


import com.example.realestatecompany.salesExecutive.CustomerLead;
import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;


public class MatchPropertiesViewController
{
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> locationCol;
    @javafx.fxml.FXML
    private ComboBox<String> propertyTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, Double> areaSqFtCol;
    @javafx.fxml.FXML
    private TextField preferredLocationTextField;
    @javafx.fxml.FXML
    private ComboBox<String> selectCustomerLeadComboBox;
    @javafx.fxml.FXML
    private TableView<PropertyListing> matchedPropertiesTableView;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyNameCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyTypeCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> availabilityStatusCol;
    @javafx.fxml.FXML
    private TextField MaxBudgetTextField;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<PropertyListing, Double> priceCol;

    private ArrayList<PropertyListing> propertyList;
    private ArrayList<CustomerLead> leadList;

    @javafx.fxml.FXML
    public void initialize() {
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        propertyNameCol.setCellValueFactory(new PropertyValueFactory<>("propertyName"));
        propertyTypeCol.setCellValueFactory(new PropertyValueFactory<>("propertyType"));
        locationCol.setCellValueFactory(new PropertyValueFactory<>("location"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        areaSqFtCol.setCellValueFactory(new PropertyValueFactory<>("areaSqFt"));
        availabilityStatusCol.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));

        propertyTypeComboBox.getItems().addAll("Any", "Apartment", "Duplex", "Penthouse", "Commercial Space", "Land Plot");

        propertyList = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        leadList = FileManager.loadList(FileManager.CUSTOMER_LEADS_FILE);
        for (CustomerLead lead : leadList) {
            selectCustomerLeadComboBox.getItems().add(lead.getLeadId());
        }
    }

    /** Picking a lead copies that customer's preferred location and budget into the search fields. */
    @javafx.fxml.FXML
    public void handleLeadSelected() {
        String leadId = selectCustomerLeadComboBox.getValue();
        if (leadId == null) return;
        for (CustomerLead lead : leadList) {
            if (lead.getLeadId().equals(leadId)) {
                preferredLocationTextField.setText(lead.getPreferredLocation());
                MaxBudgetTextField.setText(String.valueOf(lead.getBudget()));
                return;
            }
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    @javafx.fxml.FXML
    public void handleSearchMatchButton() {
        String location = preferredLocationTextField.getText().trim();
        String budgetText = MaxBudgetTextField.getText().trim();
        String type = propertyTypeComboBox.getValue();

        if (location.isEmpty() && budgetText.isEmpty() && (type == null || type.equals("Any"))) {
            ViewUtil.showWarning("No Criteria", "Enter a location, a max budget, select a property type, or pick a customer lead.");
            return;
        }

        double maxBudget = Double.MAX_VALUE;
        if (!budgetText.isEmpty()) {
            try {
                maxBudget = Double.parseDouble(budgetText);
            } catch (NumberFormatException e) {
                ViewUtil.showError("Invalid Budget", "Max budget must be a number.");
                return;
            }
            if (maxBudget <= 0) {
                ViewUtil.showError("Invalid Budget", "Max budget must be greater than 0.");
                return;
            }
        }

        ArrayList<PropertyListing> matches = new ArrayList<>();
        for (PropertyListing p : propertyList) {
            boolean available = p.getAvailabilityStatus().equalsIgnoreCase("Available");
            boolean locationOk = location.isEmpty() || p.getLocation().toLowerCase().contains(location.toLowerCase());
            boolean budgetOk = p.getPrice() <= maxBudget;
            boolean typeOk = type == null || type.equals("Any") || p.getPropertyType().equalsIgnoreCase(type);
            if (available && locationOk && budgetOk && typeOk) matches.add(p);
        }
        matchedPropertiesTableView.getItems().setAll(matches);

        if (matches.isEmpty()) {
            ViewUtil.showInfo("No Match", "No available property matches these preferences.");
        } else {
            ViewUtil.showInfo("Matches Found", matches.size() + " matching propert" + (matches.size() == 1 ? "y" : "ies") + " found.");
        }
    }

    @javafx.fxml.FXML
    public void handleShowAllButton() {
        ArrayList<PropertyListing> available = new ArrayList<>();
        for (PropertyListing p : propertyList) {
            if (p.getAvailabilityStatus().equalsIgnoreCase("Available")) available.add(p);
        }
        matchedPropertiesTableView.getItems().setAll(available);
        if (available.isEmpty()) {
            ViewUtil.showInfo("No Properties", "There are no available properties. Add listings from \"Manage Property Listings\".");
        }
    }
}
