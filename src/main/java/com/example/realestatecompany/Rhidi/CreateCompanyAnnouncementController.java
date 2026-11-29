package com.example.realestatecompany.Rhidi;

import com.example.realestatecompany.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;


public class CreateCompanyAnnouncementController
{
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TextField announcementTitelTextFields;
    @javafx.fxml.FXML
    private Label createCompanyAnnouncementLabel;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;

    ArrayList<CreateCompanyAnnouncement> companyAnnouncementArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll("General Announcement","Company notice","Meeting Notice","Policy Update");
    }


    @javafx.fxml.FXML
    public void createCompanyAnnouncementOA(ActionEvent actionEvent) {

        String announcementTitel= announcementTitelTextFields.getText();
        String category= categoryComboBox.getValue();
        String description= descriptionTextArea.getText();

        CreateCompanyAnnouncement cca = new CreateCompanyAnnouncement(
                announcementTitel,
                category,
                description
        );
    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent)throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("CEODashboard-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("CEO Dashboard");
        stage.setScene(scene);
        stage.show();

    }
    public void errorAlert(String s){
        Alert a = new Alert(Alert.AlertType.ERROR);
        a.setContentText(s);
        a.showAndWait();
    }
    public void informationAlert(String s) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setContentText(s);
        a.showAndWait();

    }

}