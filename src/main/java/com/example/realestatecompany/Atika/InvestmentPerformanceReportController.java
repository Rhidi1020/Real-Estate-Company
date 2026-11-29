package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.InvestmentPerformance;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class InvestmentPerformanceReportController
{
    @javafx.fxml.FXML
    private TextField TotalTransactionsTextField;
    @javafx.fxml.FXML
    private TableColumn<InvestmentPerformance,String>  TransactionCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentPerformance,String> ProjectCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentPerformance,String> StatusCol;
    @javafx.fxml.FXML
    private TableView<InvestmentPerformance> PerformanceTableView;
    @javafx.fxml.FXML
    private TableColumn<InvestmentPerformance,Double> AmountCol;
    @javafx.fxml.FXML
    private ComboBox<String> ProjectComboBox;
    @javafx.fxml.FXML
    private DatePicker FromDatePicker;
    @javafx.fxml.FXML
    private TextField TotalInvestedTextField;
    @javafx.fxml.FXML
    private DatePicker ToDatePicker;
    @javafx.fxml.FXML
    private TableColumn<InvestmentPerformance,String> DateCol;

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