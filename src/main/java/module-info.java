module com.example.realestatecompany {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;
    requires javafx.graphics;
    requires com.example.realestatecompany;

    opens com.example.realestatecompany to javafx.fxml;
    // PropertyValueFactory reads model getters by reflection, so the model packages must be open to javafx.base
    opens com.example.realestatecompany.salesExecutive to javafx.base;
    opens com.example.realestatecompany.legalOfficer to javafx.base;
    opens com.example.realestatecompany.anho.controller to javafx.fxml;
    opens com.example.realestatecompany.Rhidi to javafx.fxml;
    opens com.example.realestatecompany.Atika to javafx.fxml;
    opens com.example.realestatecompany.Atika.user to javafx.fxml;
    opens com.example.realestatecompany.Atika.nonuser to javafx.fxml;

    exports com.example.realestatecompany;
    exports com.example.realestatecompany.Rhidi;
    exports com.example.realestatecompany.Atika;
    exports com.example.realestatecompany.Atika.user;
    exports com.example.realestatecompany.Atika.nonuser;
    exports com.example.realestatecompany.afia.model;
    opens com.example.realestatecompany.afia.model to javafx.fxml;
    exports com.example.realestatecompany.afia.controller;
    opens com.example.realestatecompany.afia.controller to javafx.fxml;
}
