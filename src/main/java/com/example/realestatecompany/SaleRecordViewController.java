package com.example.realestatecompany;

import com.example.realestatecompany.salesExecutive.FileManager;
import com.example.realestatecompany.salesExecutive.PropertyListing;
import com.example.realestatecompany.salesExecutive.SaleRecord;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

/** Goal-8: Record confirmed property sales and generate official sales statements. */
public class SaleRecordViewController
{
    @javafx.fxml.FXML
    private TextField saleIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> propertyIdComboBox;
    @javafx.fxml.FXML
    private TextField buyerNameTextField;
    @javafx.fxml.FXML
    private TextField buyerPhoneTextField;
    @javafx.fxml.FXML
    private TextField finalSalePriceTextField;
    @javafx.fxml.FXML
    private TextField commissionRateTextField;
    @javafx.fxml.FXML
    private DatePicker saleDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodComboBox;
    @javafx.fxml.FXML
    private TextArea statementTextArea;
    @javafx.fxml.FXML
    private TableView<SaleRecord> saleRecordTableView;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, String> saleIdCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, String> buyerNameCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, String> buyerPhoneCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, Double> finalSalePriceCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, Double> commissionAmountCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, LocalDate> saleDateCol;
    @javafx.fxml.FXML
    private TableColumn<SaleRecord, String> paymentMethodCol;

    private ArrayList<SaleRecord> saleList;
    private ArrayList<PropertyListing> propertyList;

    @javafx.fxml.FXML
    public void initialize() {
        saleIdCol.setCellValueFactory(new PropertyValueFactory<>("saleId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        buyerNameCol.setCellValueFactory(new PropertyValueFactory<>("buyerName"));
        buyerPhoneCol.setCellValueFactory(new PropertyValueFactory<>("buyerPhone"));
        finalSalePriceCol.setCellValueFactory(new PropertyValueFactory<>("finalSalePrice"));
        commissionAmountCol.setCellValueFactory(new PropertyValueFactory<>("commissionAmount"));
        saleDateCol.setCellValueFactory(new PropertyValueFactory<>("saleDate"));
        paymentMethodCol.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));

        paymentMethodComboBox.getItems().addAll("Cash", "Bank Transfer", "Cheque", "Home Loan", "Installment Plan");
        statementTextArea.setEditable(false);

        propertyList = FileManager.loadList(FileManager.PROPERTY_LISTINGS_FILE);
        loadUnsoldProperties();

        saleList = FileManager.loadList(FileManager.SALE_RECORDS_FILE);
        saleRecordTableView.getItems().setAll(saleList);
    }

    /** Selecting a property pre-fills its listed price as the final sale price. */
    @javafx.fxml.FXML
    public void handlePropertySelected() {
        PropertyListing p = findProperty(propertyIdComboBox.getValue());
        if (p != null) finalSalePriceTextField.setText(String.valueOf(p.getPrice()));
    }

    @javafx.fxml.FXML
    public void handleRecordSaleButton() {
        String id = saleIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id) || ViewUtil.isEmpty(buyerNameTextField.getText()) || ViewUtil.isEmpty(buyerPhoneTextField.getText())
                || ViewUtil.isEmpty(finalSalePriceTextField.getText()) || ViewUtil.isEmpty(commissionRateTextField.getText())) {
            ViewUtil.showError("Missing Fields", "Sale ID, Buyer Name, Phone, Final Price and Commission Rate are required.");
            return;
        }
        if (propertyIdComboBox.getValue() == null || paymentMethodComboBox.getValue() == null) {
            ViewUtil.showError("Missing Selection", "Please select the property and payment method.");
            return;
        }
        if (saleDatePicker.getValue() == null) {
            ViewUtil.showError("Missing Date", "Please pick the sale date.");
            return;
        }
        if (saleDatePicker.getValue().isAfter(LocalDate.now())) {
            ViewUtil.showError("Invalid Date", "A confirmed sale cannot have a future date.");
            return;
        }
        if (!ViewUtil.isValidPhone(buyerPhoneTextField.getText())) {
            ViewUtil.showError("Invalid Phone", "Phone must be 11 digits and start with 01.");
            return;
        }
        for (SaleRecord s : saleList) {
            if (s.getSaleId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A sale with ID " + id + " already exists.");
                return;
            }
        }
        double price, rate;
        try {
            price = Double.parseDouble(finalSalePriceTextField.getText().trim());
            rate = Double.parseDouble(commissionRateTextField.getText().trim());
        } catch (NumberFormatException e) {
            ViewUtil.showError("Invalid Number", "Final price and commission rate must be numbers.");
            return;
        }
        if (price <= 0) {
            ViewUtil.showError("Invalid Price", "Final sale price must be greater than 0.");
            return;
        }
        if (rate < 0 || rate > 10) {
            ViewUtil.showError("Invalid Rate", "Commission rate must be between 0 and 10 percent.");
            return;
        }
        double commission = Math.round(price * rate / 100.0 * 100.0) / 100.0;
        SaleRecord sale = new SaleRecord(buyerNameTextField.getText().trim(), buyerPhoneTextField.getText().trim(), commission,
                price, paymentMethodComboBox.getValue(), propertyIdComboBox.getValue(), saleDatePicker.getValue(), id);
        saleList.add(sale);
        FileManager.saveList(FileManager.SALE_RECORDS_FILE, saleList);

        // mark the property as Sold so it no longer appears in matching / listings as available
        PropertyListing p = findProperty(sale.getPropertyId());
        if (p != null) {
            p.setAvailabilityStatus("Sold");
            FileManager.saveList(FileManager.PROPERTY_LISTINGS_FILE, propertyList);
        }
        loadUnsoldProperties();
        saleRecordTableView.getItems().setAll(saleList);

        saleIdTextField.clear();
        buyerNameTextField.clear();
        buyerPhoneTextField.clear();
        finalSalePriceTextField.clear();
        commissionRateTextField.clear();
        saleDatePicker.setValue(null);
        paymentMethodComboBox.setValue(null);
        ViewUtil.showInfo("Sale Recorded", "Sale " + id + " recorded. Property " + sale.getPropertyId() + " is now marked as Sold.");
    }

    @javafx.fxml.FXML
    public void handleGenerateStatementButton() {
        SaleRecord s = saleRecordTableView.getSelectionModel().getSelectedItem();
        if (s == null) {
            ViewUtil.showWarning("No Selection", "Please select a sale record to generate its statement.");
            return;
        }
        PropertyListing p = findProperty(s.getPropertyId());
        String statement = "=============================================\n"
                + "        EAST WEST PROPERTIES, BASHUNDHARA\n"
                + "          OFFICIAL SALES STATEMENT\n"
                + "=============================================\n"
                + "Statement Date : " + LocalDate.now() + "\n"
                + "Sale ID        : " + s.getSaleId() + "\n"
                + "Sale Date      : " + s.getSaleDate() + "\n\n"
                + "PROPERTY\n"
                + "  ID           : " + s.getPropertyId() + "\n"
                + (p == null ? "" : "  Name         : " + p.getPropertyName() + "\n"
                + "  Type         : " + p.getPropertyType() + "\n"
                + "  Location     : " + p.getLocation() + "\n"
                + "  Area         : " + p.getAreaSqFt() + " sq ft\n")
                + "\nBUYER\n"
                + "  Name         : " + s.getBuyerName() + "\n"
                + "  Phone        : " + s.getBuyerPhone() + "\n\n"
                + "PAYMENT\n"
                + String.format("  Final Price  : %,.2f BDT%n", s.getFinalSalePrice())
                + "  Method       : " + s.getPaymentMethod() + "\n"
                + String.format("  Commission   : %,.2f BDT%n", s.getCommissionAmount())
                + "\n---------------------------------------------\n"
                + "Authorised by: Sales Executive\n";
        statementTextArea.setText(statement);
        String fileName = "SalesStatement_" + s.getSaleId() + ".txt";
        if (ViewUtil.writeTextFile(fileName, statement)) {
            ViewUtil.showInfo("Statement Generated", "Sales statement saved as " + fileName);
        }
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    private void loadUnsoldProperties() {
        propertyIdComboBox.getItems().clear();
        for (PropertyListing p : propertyList) {
            if (!p.getAvailabilityStatus().equals("Sold")) propertyIdComboBox.getItems().add(p.getPropertyId());
        }
    }

    private PropertyListing findProperty(String id) {
        if (id == null) return null;
        for (PropertyListing p : propertyList) {
            if (p.getPropertyId().equals(id)) return p;
        }
        return null;
    }
}
