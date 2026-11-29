package com.example.realestatecompany.atika;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class InvestmentPerformanceReportController
{
    @javafx.fxml.FXML
    private TextField TotalTransactionsTextField;
    @javafx.fxml.FXML
    private TableColumn TransactionCol;
    @javafx.fxml.FXML
    private TableColumn ProjectCol;
    @javafx.fxml.FXML
    private TableColumn StatusCol;
    @javafx.fxml.FXML
    private TableView PerformanceTableView;
    @javafx.fxml.FXML
    private TableColumn AmountCol;
    @javafx.fxml.FXML
    private ComboBox ProjectComboBox;
    @javafx.fxml.FXML
    private DatePicker FromDatePicker;
    @javafx.fxml.FXML
    private TextField TotalInvestedTextField;
    @javafx.fxml.FXML
    private DatePicker ToDatePicker;
    @javafx.fxml.FXML
    private TableColumn DateCol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleDownloadReportButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleFilterReportButton(ActionEvent actionEvent) {
    }
}