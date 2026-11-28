package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.model.Property;
import com.example.realestatecompany.anho.model.PropertyComparison;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class PropertyComparisonController {
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, String> propertyTypeColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, String> locationColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, String> statusColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, Double> areaColumn;
    @javafx.fxml.FXML
    private TableView<PropertyComparison> comparisonTableView;
    @javafx.fxml.FXML
    private TextField propertyIdField;
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, Double> priceColumn;
    @javafx.fxml.FXML
    private TableColumn<PropertyComparison, Integer> propertyIdColumn;

    @javafx.fxml.FXML
    public void removePropertyButton() {
    }

    @javafx.fxml.FXML
    public void addPropertyButton() {
    }

    @javafx.fxml.FXML
    public void comparePropertyButton() {
    }
}
