module com.example.realestatecompany {
        requires javafx.controls;
        requires javafx.fxml;

        opens com.example.realestatecompany to javafx.fxml;
        opens com.example.realestatecompany.atika to javafx.fxml;
        opens com.example.realestatecompany.atika.user to javafx.fxml;
        opens com.example.realestatecompany.atika.nonuser to javafx.fxml;

        exports com.example.realestatecompany;
        exports com.example.realestatecompany.atika;
        exports com.example.realestatecompany.atika.user;
        exports com.example.realestatecompany.atika.nonuser;
        }