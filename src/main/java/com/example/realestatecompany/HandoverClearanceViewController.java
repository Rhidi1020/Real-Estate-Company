package com.example.realestatecompany;

import com.example.realestatecompany.legalOfficer.*;
import com.example.realestatecompany.salesExecutive.SaleRecord;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.time.LocalDate;
import java.util.ArrayList;

/** Legal Goal-8: Coordinate handover legal sign-off and issue final legal clearance for sold properties. */
public class HandoverClearanceViewController
{
    @javafx.fxml.FXML
    private TextField clearanceIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> saleIdComboBox;
    @javafx.fxml.FXML
    private TextField propertyIdTextField;
    @javafx.fxml.FXML
    private TextField buyerNameTextField;
    @javafx.fxml.FXML
    private DatePicker handoverDatePicker;
    @javafx.fxml.FXML
    private CheckBox paymentClearedCheckBox;
    @javafx.fxml.FXML
    private CheckBox possessionHandedCheckBox;
    @javafx.fxml.FXML
    private CheckBox documentsDeliveredCheckBox;
    @javafx.fxml.FXML
    private TextArea clearanceTextArea;
    @javafx.fxml.FXML
    private TableView<HandoverClearance> handoverTableView;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, String> clearanceIdCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, String> saleIdCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, String> propertyIdCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, String> buyerNameCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, LocalDate> handoverDateCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, Boolean> paymentClearedCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, Boolean> possessionHandedCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, Boolean> documentsDeliveredCol;
    @javafx.fxml.FXML
    private TableColumn<HandoverClearance, String> clearanceStatusCol;

    private ArrayList<HandoverClearance> clearanceList;
    private ArrayList<SaleRecord> saleList;

    @javafx.fxml.FXML
    public void initialize() {
        clearanceIdCol.setCellValueFactory(new PropertyValueFactory<>("clearanceId"));
        saleIdCol.setCellValueFactory(new PropertyValueFactory<>("saleId"));
        propertyIdCol.setCellValueFactory(new PropertyValueFactory<>("propertyId"));
        buyerNameCol.setCellValueFactory(new PropertyValueFactory<>("buyerName"));
        handoverDateCol.setCellValueFactory(new PropertyValueFactory<>("handoverDate"));
        paymentClearedCol.setCellValueFactory(new PropertyValueFactory<>("paymentCleared"));
        possessionHandedCol.setCellValueFactory(new PropertyValueFactory<>("possessionHanded"));
        documentsDeliveredCol.setCellValueFactory(new PropertyValueFactory<>("documentsDelivered"));
        clearanceStatusCol.setCellValueFactory(new PropertyValueFactory<>("clearanceStatus"));

        // Only properties the Sales Executive recorded as sold can be handed over
        saleList = FileManager.loadList(FileManager.SALE_RECORDS_FILE);
        for (SaleRecord s : saleList) saleIdComboBox.getItems().add(s.getSaleId());
        propertyIdTextField.setEditable(false);
        buyerNameTextField.setEditable(false);
        clearanceTextArea.setEditable(false);

        clearanceList = FileManager.loadList(FileManager.HANDOVER_CLEARANCES_FILE);
        handoverTableView.getItems().setAll(clearanceList);
    }

    @javafx.fxml.FXML
    public void handleSaleSelected() {
        SaleRecord s = findSale(saleIdComboBox.getValue());
        if (s == null) return;
        propertyIdTextField.setText(s.getPropertyId());
        buyerNameTextField.setText(s.getBuyerName());
    }

    @javafx.fxml.FXML
    public void handleCreateButton() {
        String id = clearanceIdTextField.getText().trim();
        if (ViewUtil.isEmpty(id)) {
            ViewUtil.showError("Missing Field", "Clearance ID cannot be empty.");
            return;
        }
        SaleRecord sale = findSale(saleIdComboBox.getValue());
        if (sale == null) {
            ViewUtil.showError("No Sale", "Please select a confirmed sale (recorded by the Sales Executive).");
            return;
        }
        if (handoverDatePicker.getValue() == null) {
            ViewUtil.showError("Missing Date", "Please pick the planned handover date.");
            return;
        }
        if (handoverDatePicker.getValue().isBefore(sale.getSaleDate())) {
            ViewUtil.showError("Invalid Date", "Handover date cannot be before the sale date (" + sale.getSaleDate() + ").");
            return;
        }
        for (HandoverClearance h : clearanceList) {
            if (h.getClearanceId().equalsIgnoreCase(id)) {
                ViewUtil.showError("Duplicate ID", "A clearance with ID " + id + " already exists.");
                return;
            }
            if (h.getSaleId().equals(sale.getSaleId())) {
                ViewUtil.showError("Already Exists", "Sale " + sale.getSaleId() + " already has handover record " + h.getClearanceId() + ".");
                return;
            }
        }
        clearanceList.add(new HandoverClearance(id, sale.getSaleId(), sale.getPropertyId(), sale.getBuyerName(),
                handoverDatePicker.getValue(), paymentClearedCheckBox.isSelected(), possessionHandedCheckBox.isSelected(),
                documentsDeliveredCheckBox.isSelected(), "Pending Sign-off"));
        saveAndRefresh();
        clearanceIdTextField.clear();
        saleIdComboBox.setValue(null);
        propertyIdTextField.clear();
        buyerNameTextField.clear();
        handoverDatePicker.setValue(null);
        ViewUtil.showInfo("Handover Created", "Handover record " + id + " created.");
    }

    /** Applies the ticked handover steps to the selected record and signs it off if all are complete. */
    @javafx.fxml.FXML
    public void handleSignOffButton() {
        HandoverClearance h = handoverTableView.getSelectionModel().getSelectedItem();
        if (h == null) {
            ViewUtil.showWarning("No Selection", "Please select a handover record.");
            return;
        }
        if (!h.getClearanceStatus().equals("Pending Sign-off")) {
            ViewUtil.showWarning("Already Signed", "This handover has already been signed off.");
            return;
        }
        h.setPaymentCleared(paymentClearedCheckBox.isSelected());
        h.setPossessionHanded(possessionHandedCheckBox.isSelected());
        h.setDocumentsDelivered(documentsDeliveredCheckBox.isSelected());
        if (!h.allHandoverStepsDone()) {
            saveAndRefresh();
            ViewUtil.showError("Cannot Sign Off", "Full payment, possession and original documents must all be completed before legal sign-off.");
            return;
        }
        h.setClearanceStatus("Signed Off");
        saveAndRefresh();
        ViewUtil.showInfo("Signed Off", "Handover " + h.getClearanceId() + " has been legally signed off.");
    }

    /** Final clearance needs: sign-off, a Clear title, completed registration and no unresolved legal case. */
    @javafx.fxml.FXML
    public void handleIssueFinalClearanceButton() {
        HandoverClearance h = handoverTableView.getSelectionModel().getSelectedItem();
        if (h == null) {
            ViewUtil.showWarning("No Selection", "Please select a handover record.");
            return;
        }
        if (h.getClearanceStatus().equals("Final Clearance Issued")) {
            ViewUtil.showWarning("Already Issued", "Final clearance was already issued for this property.");
            return;
        }
        StringBuilder problems = new StringBuilder();
        if (!h.getClearanceStatus().equals("Signed Off")) problems.append("- Handover has not been legally signed off\n");

        boolean titleClear = false;
        ArrayList<OwnershipRecord> titles = FileManager.loadList(FileManager.OWNERSHIP_RECORDS_FILE);
        for (OwnershipRecord r : titles) {
            if (r.getPropertyId().equals(h.getPropertyId()) && r.getTitleStatus().equals("Clear")) titleClear = true;
        }
        if (!titleClear) problems.append("- No ownership record with a Clear title (Goal 1)\n");

        boolean registered = false;
        ArrayList<RegistrationDocument> regs = FileManager.loadList(FileManager.REGISTRATION_DOCUMENTS_FILE);
        for (RegistrationDocument r : regs) {
            if (r.getPropertyId().equals(h.getPropertyId()) && r.getRegistrationStatus().equals("Registered")) registered = true;
        }
        if (!registered) problems.append("- Property registration is not completed (Goal 4)\n");

        ArrayList<LegalCase> cases = FileManager.loadList(FileManager.LEGAL_CASES_FILE);
        for (LegalCase c : cases) {
            if (c.getPropertyId().equals(h.getPropertyId())
                    && (c.getCaseStatus().equals("Open") || c.getCaseStatus().equals("In Progress"))) {
                problems.append("- Unresolved legal case ").append(c.getCaseId()).append(" (Goal 6)\n");
            }
        }
        if (problems.length() > 0) {
            ViewUtil.showError("Cannot Issue Final Clearance", problems.toString());
            return;
        }
        h.setClearanceStatus("Final Clearance Issued");
        saveAndRefresh();
        String cert = "=============================================\n"
                + "   FINAL LEGAL CLEARANCE\n"
                + "   East West Properties, Bashundhara\n"
                + "=============================================\n"
                + "Clearance No. : FLC-" + h.getClearanceId() + "\n"
                + "Sale ID       : " + h.getSaleId() + "\n"
                + "Property ID   : " + h.getPropertyId() + "\n"
                + "Buyer         : " + h.getBuyerName() + "\n"
                + "Handover Date : " + h.getHandoverDate() + "\n"
                + "Issued On     : " + LocalDate.now() + "\n\n"
                + "Title verified, registration completed, no pending disputes,\n"
                + "payment received, possession and original documents delivered.\n"
                + "The property is legally cleared and handed over to the buyer.\n\n"
                + "Signed: ____________________  (Legal Officer)\n";
        clearanceTextArea.setText(cert);
        ViewUtil.writeTextFile("FinalClearance_" + h.getClearanceId() + ".txt", cert);
        ViewUtil.showInfo("Final Clearance Issued", "Property " + h.getPropertyId() + " is fully cleared.");
    }

    @javafx.fxml.FXML
    public void handleDeleteButton() {
        HandoverClearance h = handoverTableView.getSelectionModel().getSelectedItem();
        if (h == null) {
            ViewUtil.showWarning("No Selection", "Please select a handover record to delete.");
            return;
        }
        if (h.getClearanceStatus().equals("Final Clearance Issued")) {
            ViewUtil.showError("Cannot Delete", "A record with final clearance issued cannot be deleted.");
            return;
        }
        if (ViewUtil.confirm("Delete Handover", "Delete handover record " + h.getClearanceId() + "?")) {
            clearanceList.remove(h);
            saveAndRefresh();
        }
    }

    @javafx.fxml.FXML
    public void handleTableClick(MouseEvent event) {
        HandoverClearance h = handoverTableView.getSelectionModel().getSelectedItem();
        if (h == null) return;
        paymentClearedCheckBox.setSelected(h.isPaymentCleared());
        possessionHandedCheckBox.setSelected(h.isPossessionHanded());
        documentsDeliveredCheckBox.setSelected(h.isDocumentsDelivered());
    }

    @javafx.fxml.FXML
    public void handleBackButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }

    private SaleRecord findSale(String saleId) {
        if (saleId == null) return null;
        for (SaleRecord s : saleList) {
            if (s.getSaleId().equals(saleId)) return s;
        }
        return null;
    }

    private void saveAndRefresh() {
        FileManager.saveList(FileManager.HANDOVER_CLEARANCES_FILE, clearanceList);
        handoverTableView.getItems().setAll(clearanceList);
        handoverTableView.refresh();
    }
}
