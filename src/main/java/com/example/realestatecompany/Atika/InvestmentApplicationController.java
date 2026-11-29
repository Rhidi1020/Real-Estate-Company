package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.InvestmentApplication;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

public class InvestmentApplicationController
{
    @javafx.fxml.FXML
    private TextArea NotesTextArea;
    @javafx.fxml.FXML
    private TableColumn<InvestmentApplication,String> ProjectCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentApplication,String> StatusCol;
    @javafx.fxml.FXML
    private TextField InvestmentAmountTextField;
    @javafx.fxml.FXML
    private TableView<InvestmentApplication> InvestmentApplicationTableView;
    @javafx.fxml.FXML
    private TableColumn<InvestmentApplication,String> ApplicationIDCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentApplication,Double> AmountCol;
    @javafx.fxml.FXML
    private ComboBox<String> ProjectComboBox;
    @javafx.fxml.FXML
    private Text transportArrangementTableView;
    @javafx.fxml.FXML
    private ComboBox<String> InvestmentTypeComboBox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void HandleSubmitApplicationButton(ActionEvent actionEvent) {
    }
}