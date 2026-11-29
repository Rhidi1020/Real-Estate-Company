module com.example.realestatecompany {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.realestatecompany to javafx.fxml;
    // PropertyValueFactory reads model getters by reflection, so the model packages must be open to javafx.base
    opens com.example.realestatecompany.salesExecutive to javafx.base;
    opens com.example.realestatecompany.legalOfficer to javafx.base;
    exports com.example.realestatecompany;
}
