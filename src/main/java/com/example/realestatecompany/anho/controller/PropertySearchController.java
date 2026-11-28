package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.model.PropertySearch;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PropertySearchController {
    @javafx.fxml.FXML
    private ComboBox<String> propertyTypeComboBox;
    @javafx.fxml.FXML
    private TextField locationField;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, String> propertyTypeColumn;
    @javafx.fxml.FXML
    private TextField minPriceField;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, String> locationColumn;
    @javafx.fxml.FXML
    private TextField maxPriceField;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, String> statusColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, Double> areaColumn;
    @javafx.fxml.FXML
    private TableView<PropertySearch> propertyTableView;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, Double> priceColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertySearch, Integer> propertyIdColumn;

    @javafx.fxml.FXML
    public void clearButton() {
    }

    @javafx.fxml.FXML
    public void searchPropertiesButton() {
    }
}
