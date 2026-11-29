package com.example.realestatecompany;

import javafx.event.ActionEvent;

/** Main dashboard: choose which user to log in as. */
public class HelloController {

    @javafx.fxml.FXML
    public void openSalesExecutiveButton(ActionEvent event) {
        ViewUtil.switchScene(event, "sales-executive-view.fxml", "Sales Executive Dashboard");
    }

    @javafx.fxml.FXML
    public void openLegalOfficerButton(ActionEvent event) {
        ViewUtil.switchScene(event, "legal-officer-view.fxml", "Legal Officer Dashboard");
    }
}
