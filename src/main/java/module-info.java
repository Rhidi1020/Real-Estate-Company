module com.example.realestatecompany {
        requires javafx.controls;
        requires javafx.fxml;

        opens com.example.realestatecompany to javafx.fxml;
        opens com.example.realestatecompany.Atika to javafx.fxml;
        opens com.example.realestatecompany.Atika.user to javafx.fxml;
        opens com.example.realestatecompany.Atika.nonuser to javafx.fxml;

        exports com.example.realestatecompany;
        exports com.example.realestatecompany.Atika;
        exports com.example.realestatecompany.Atika.user;
        exports com.example.realestatecompany.Atika.nonuser;
        }