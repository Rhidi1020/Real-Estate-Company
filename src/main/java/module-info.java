module com.example.realestatecompany {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.xml;
    requires javafx.graphics;

    opens com.example.realestatecompany to javafx.fxml;
    opens com.example.realestatecompany.anho.controller to javafx.fxml;
    opens com.example.realestatecompany.Rhidi to javafx.fxml;

    exports com.example.realestatecompany;
    exports com.example.realestatecompany.Rhidi;
}