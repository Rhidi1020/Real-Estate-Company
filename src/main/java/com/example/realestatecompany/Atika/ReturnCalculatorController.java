package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.ReturnCalculation;
import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class ReturnCalculatorController
{
    @javafx.fxml.FXML
    private TextField ReturnRateTextField;
    @javafx.fxml.FXML
    private TextField EstimatedProfitTextField;
    @javafx.fxml.FXML
    private TextField InvestmentAmountTextField;
    @javafx.fxml.FXML
    private TextField TotalValueTextField;
    @javafx.fxml.FXML
    private TableColumn<ReturnCalculation, Double>  ProfitCol;
    @javafx.fxml.FXML
    private TableColumn<ReturnCalculation, Double>  AmountCol;
    @javafx.fxml.FXML
    private TextField InvestmentPeriodTextField;
    @javafx.fxml.FXML
    private TableColumn<ReturnCalculation, Integer>  PeriodCol;
    @javafx.fxml.FXML
    private TableView<ReturnCalculation>  ComparisonTableView;
    @javafx.fxml.FXML
    private Text MeetingRoomManagementTableView;
    @javafx.fxml.FXML
    private TextField EstimatedReturnTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleCalculateReturnButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleCompareButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleAddAnotherInvestmentButton(ActionEvent actionEvent) {
    }
}