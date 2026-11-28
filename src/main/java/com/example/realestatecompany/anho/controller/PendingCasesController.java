package com.example.realestatecompany.anho.controller;

import com.example.realestatecompany.anho.model.PendingCaseViewer;
import com.example.realestatecompany.anho.model.SupportCase;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class PendingCasesController {
    @javafx.fxml.FXML
    private TableColumn<SupportCase, Integer> clientIdColumn;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, String> priorityColumn;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, Integer> caseIdColumn;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TextField searchKeywordField;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, LocalDate> openedDateColumn;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, String> statusColumn;
    @javafx.fxml.FXML
    private TableView<SupportCase> pendingCasesTableView;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, String> categoryColumn;
    @javafx.fxml.FXML
    private TableColumn<SupportCase, Integer> complaintIdColumn;

    @javafx.fxml.FXML
    public void searchPendingCasesButton() {
    }

    @javafx.fxml.FXML
    public void viewPendingCasesBButton() {
    }
}
