package com.example.realestatecompany;

import javafx.event.ActionEvent;

public class SalesExecutiveViewController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void openManageLeadsButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "manage-customer-leads-view.fxml", "Goal 1 - Manage Customer Leads");
    }

    @javafx.fxml.FXML
    public void openSearchAndMatchPropertiesButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "match-properties-view.fxml", "Goal 2 - Search & Match Properties");
    }

    @javafx.fxml.FXML
    public void openHandleCustomerInquiriesButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "customer-inquiry-view.fxml", "Goal 3 - Customer Inquiries");
    }

    @javafx.fxml.FXML
    public void openCreatePromotionalAdButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "advertisement-view.fxml", "Goal 4 - Promotional Advertisements");
    }

    @javafx.fxml.FXML
    public void openManagePropertyListingsButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "property-listing-view.fxml", "Goal 5 - Property Listings");
    }

    @javafx.fxml.FXML
    public void openScheduleSiteVisitsButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "site-visit-view.fxml", "Goal 6 - Site Visits");
    }

    @javafx.fxml.FXML
    public void openTrackAdEngagementButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "ad-engagement-view.fxml", "Goal 7 - Ad Engagement");
    }

    @javafx.fxml.FXML
    public void openRecordConfirmedSalesButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "sale-record-view.fxml", "Goal 8 - Confirmed Sales");
    }

    @javafx.fxml.FXML
    public void handleLogoutButton(ActionEvent actionEvent) {
        ViewUtil.switchScene(actionEvent, "hello-view.fxml", "East West Properties");
    }
}
