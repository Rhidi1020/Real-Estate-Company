package com.example.realestatecompany.Atika;

import com.example.realestatecompany.Atika.nonuser.InvestmentDocument;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import javafx.event.ActionEvent;

public class InvestmentDocumentsController
{
    @javafx.fxml.FXML
    private TableColumn<InvestmentDocument,String> StatusCol;
    @javafx.fxml.FXML
    private TextField ToDateTextField;
    @javafx.fxml.FXML
    private ComboBox<String> DocumentTypeComboBox;
    @javafx.fxml.FXML
    private TextField FromDateTextField;
    @javafx.fxml.FXML
    private ComboBox<String> SearchDocumentTypeComboBox;
    @javafx.fxml.FXML
    private TableColumn<InvestmentDocument,String> updateDateCol;
    @javafx.fxml.FXML
    private TextField DocumentNameTextField;
    @javafx.fxml.FXML
    private TableView<InvestmentDocument> InvestmentDocumentsTableView;
    @javafx.fxml.FXML
    private TableColumn<InvestmentDocument,String> DocumentCol;
    @javafx.fxml.FXML
    private TableColumn<InvestmentDocument,String> TypeCol;
    @javafx.fxml.FXML
    private TextField SearchDocumentNameTextField;
    @javafx.fxml.FXML
    private Text transportArrangementTableView;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void HandleChooseFileButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HandleDeleteButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HandleDownLoadButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HandleSearchButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HandleViewButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void HandleUploadButton(ActionEvent actionEvent) {
    }
}