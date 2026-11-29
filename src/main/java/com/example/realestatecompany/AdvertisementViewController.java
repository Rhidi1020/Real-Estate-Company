package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.Advertisement;
import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

/** Goal-4: Create and publish promotional advertisements for properties and projects. */
public class AdvertisementViewController
{
    @javafx.fxml.FXML
    private TextField adIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private TextField adTitleTextField;
    @javafx.fxml.FXML
    private ComboBox<String> platformComboBox;
    @javafx.fxml.FXML
    private TextField adBudgetTextField;
    @javafx.fxml.FXML
    private TableView<Advertisement> advertisementTableView;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adIdCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adTitleCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> platformCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Double> adBudgetCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Integer> viewsCountCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, Integer> clicksCountCol;
    @javafx.fxml.FXML
    private TableColumn<Advertisement, String> adStatusCol;

    private ArrayList<Advertisement> adList;

    @javafx.fxml.FXML
    public void initialize() {
        adIdCol.setCellValueFactory(new PropertyValueFactory<>("adId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        adTitleCol.setCellValueFactory(new PropertyValueFactory<>("adTitle"));
        platformCol.setCellValueFactory(new PropertyValueFactory<>("platform"));
        adBudgetCol.setCellValueFactory(new PropertyValueFactory<>("adBudget"));
        viewsCountCol.setCellValueFactory(new PropertyValueFactory<>("viewsCount"));
        clicksCountCol.setCellValueFactory(new PropertyValueFactory<>("clicksCount"));
        adStatusCol.setCellValueFactory(new PropertyValueFactory<>("adStatus"));

        platformComboBox.getItems().addAll("Facebook", "Google Ads", "YouTube", "Company Website", "Newspaper", "Billboard");

        ArrayList<PropertyListing> properties = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        for (PropertyListing p : properties) propertyIdComboBox.getItems().add(p.getPropertyId());

        adList = FileManager.loadList(FileManager.ADVERTISEMENTS_FILE);
        advertisementTableView.getItems().setAll(adList);
    }

    @javafx.fxml.FXML
    public void handleCreateAdButton() {
        String id = adIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(adTitleTextField.getText()) || ViewUtil.isEmpty(adBudgetTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Ad ID, Ad Title and Budget are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || platformComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select both a property and a platform.");
            return;
        }
        for (Advertisement ad : adList) {
            if (ad.getAdId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "An advertisement with ID " + id + " already exists.");
                return;
            }
        }
        double budget;
        try {
            budget = Double.parseDouble(adBudgetTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Budget", "Ad budget must be a number.");
            return;
        }
        if (budget <= 0) {
            ViewUtil.showError("Invalid Budget", "Ad budget must be greater than 0.");
            return;
        }
        adList.add(new Advertisement(budget, id, "Draft", adTitleTextField.getText().trim(), 0,
                platformComboBox.getValue(), propertyIdComboBox.getValue(), 0));
        saveAndRefresh();
        adIdTextField.clear();
        adTitleTextField.clear();
        adBudgetTextField.clear();
        propertyIdComboBox.setValue(null);
        platformComboBox.setValue(null);
        ViewUtil.showInfo("Ad Created", "Advertisement " + id + " saved as Draft. Select it and press \"Publish Selected\" to go live.");
    }

    @javafx.fxml.FXML
    public void handlePublishButton() {
        Advertisement selected = advertisementTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an advertisement to publish.");
            return;
        }
        if (selected.getAdStatus().equals("Published")) {
            ViewUtil.showWarning("Already Published", "This advertisement is already published.");
            return;
        }
        selected.setAdStatus("Published");
        saveAndRefresh();
        ViewUtil.showInfo("Published", "Advertisement \"" + selected.getAdTitle() + "\" is now live on " + selected.getPlatform() + ".");
    }

    @javafx.fxml.FXML
    public void handleEndAdButton() {
        Advertisement selected = advertisementTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an advertisement to end.");
            return;
        }
        if (!selected.getAdStatus().equals("Published")) {
            ViewUtil.showWarning("Not Live", "Only a published advertisement can be ended.");
            return;
        }
        selected.setAdStatus("Ended");
        saveAndRefresh();
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        Advertisement selected = advertisementTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            ViewUtil.showWarning("No Selection", "Please select an advertisement to delete.");
            return;
        }
        if (ViewUtil.confirm("Delete Ad", "Delete advertisement " + selected.getAdId() + "?")) {
            adList.remove(selected);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.ADVERTISEMENTS_FILE, adList);
        advertisementTableView.getItems().setAll(adList);
        advertisementTableView.refresh();
    }
}
