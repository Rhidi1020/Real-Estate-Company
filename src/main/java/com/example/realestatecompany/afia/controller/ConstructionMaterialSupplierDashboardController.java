
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.WindowHelper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import java.io.IOException;

public class ConstructionMaterialSupplierDashboardController {

    @FXML
    public void initialize() {
    }

    @FXML
    public void issueSupplyInvoiceButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/issue-supply-invoice.fxml",
                "Issue Supply Invoice"
        );
    }
    @FXML
    public void addMaterialButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/add-material.fxml",
                "Add Material"
        );
    }

    @FXML
    public void submitMaterialQuotationButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/submit-material-quotation.fxml",
                "Submit Material Quotation"
        );
    }

    @FXML
    public void updateMaterialAvailabilityButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/update-material-availability.fxml",
                "Update Material Availability"
        );
    }

    @FXML
    public void recordMaterialReturnButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/record-material-return.fxml",
                "Record Material Return"
        );
    }

    @FXML
    public void updateMaterialPriceButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/update-material-price.fxml",
                "Update Material Price"
        );
    }

    @FXML
    public void generateDeliveryHistoryReportButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/generate-delivery-history-report.fxml",
                "Delivery History Report"
        );
    }

    @FXML
    public void recordDeliveryButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/construction_material_supplier/record-delivery.fxml",
                "Record Delivery"
        );
    }
}
