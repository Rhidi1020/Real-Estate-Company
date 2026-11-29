package com.example.realestatecompany.Atika;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class InvestmentDashBoardController {
    private void openPage(ActionEvent event, String fileName) {
        try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/realestatecompany/Atika/" + fileName));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void HandleMyInvestmentPortfolioButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentPortfolio.fxml");
    }


    @FXML
    public void HandlePaymentsTransactionsButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentTransactions.fxml");
    }


    @FXML
    public void HandleMyDocumentsButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentDocuments.fxml");
    }


    @FXML
    public void HandleInvestmentApplicationButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentApplication.fxml");
    }

    @FXML
    public void HandleInvestmentPerformanceReportButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentPerformanceReport.fxml");
    }


    @FXML
    public void HandleLogOutButton(ActionEvent actionEvent) {
        openPage(actionEvent, "login-view.fxml");
    }


    @FXML
    public void HandleReturnCalculatorButton(ActionEvent actionEvent) {
        openPage(actionEvent, "ReturnCalculator.fxml");
    }


    @FXML
    public void HandleMyProfileButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestorProfile.fxml");
    }


    @FXML
    public void HandleInvestmentRequestsButton(ActionEvent actionEvent) {
        openPage(actionEvent, "InvestmentRequests.fxml");
    }
}