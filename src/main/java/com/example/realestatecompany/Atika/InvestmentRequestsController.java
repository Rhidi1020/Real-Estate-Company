package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.InvestmentRequest;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import javafx.event.ActionEvent;

public class InvestmentRequestsController
{
    @javafx.fxml.FXML
    private TableColumn<InvestmentRequest, String> ProjectCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentRequest, String> StatusCol;
    @javafx.fxml.FXML
    private ComboBox<String> RequestTypeComboBox;
    @javafx.fxml.FXML
    private TextArea DescriptionTextArea;
    @javafx.fxml.FXML
    private TextField AttachmentTextField;
    @javafx.fxml.FXML
    private Text MeetingRoomManagementTableView;
    @javafx.fxml.FXML
    private TableView<InvestmentRequest> RequestTableView;
    @javafx.fxml.FXML
    private TableColumn<InvestmentRequest, String> RequestIdCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentRequest, String> RequestTypeCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentRequest, String> DateCol;
    @javafx.fxml.FXML
    private ComboBox<String> InvestmentComboBox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @Deprecated
    public void HandleSubmitApplicationButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSubmitRequestButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleCancelRequestButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleViewDetailsButton(ActionEvent actionEvent) {
    }
}