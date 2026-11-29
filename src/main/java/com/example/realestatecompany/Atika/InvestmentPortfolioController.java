package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.Investment;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.text.Text;

public class InvestmentPortfolioController
{
    @javafx.fxml.FXML
    private TableColumn<Investment,String>  ProjectCol;
    @javafx.fxml.FXML
    private TableColumn<Investment, String>  StatusCol;
    @javafx.fxml.FXML
    private TableView<Investment>  InvestmentTableView;
    @javafx.fxml.FXML
    private Text MeetingRoomManagementTableView;
    @javafx.fxml.FXML
    private TextField PortfolioProjecttextField;
    @javafx.fxml.FXML
    private DatePicker InvestmentDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<Investment, String>  DateCol;
    @javafx.fxml.FXML
    private ComboBox<String>  StatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String>  InvestmentTypeComboBox;
    @javafx.fxml.FXML
    private TextArea NotesTextArea;
    @javafx.fxml.FXML
    private TextField InvestmentAmountTextField;
    @javafx.fxml.FXML
    private TableColumn<Investment, String>  AmountCol;
    @javafx.fxml.FXML
    private TableColumn<Investment, String>  NotesCol;
    @javafx.fxml.FXML
    private TableColumn<Investment, String>  InvestmentIdCol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleAddInvestmentButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleEditInvestmentButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSearchInvestmentButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSaveChangesButton(ActionEvent actionEvent) {
    }
}