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

public class CreateCompanyPolicyController
{
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TextField policyTitleTextFields;
    @javafx.fxml.FXML
    private Label createComapnyPolicyLabel;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;

    ArrayList<CreateCompanyPolicy> createCompanyPolicyArrayList = new ArrayList<>();

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll("Employee Policy","Financial Policy", "Leave Policy");

    }


    @javafx.fxml.FXML
    public void createCompanyPolicyOA(ActionEvent actionEvent) {

        String policyTitel= policyTitleTextFields.getText();
        String category= categoryComboBox.getValue();
        String description= descriptionTextArea.getText();

        CreateCompanyPolicy ccp = new CreateCompanyPolicy(
                policyTitel,
                category,
                description

        );

    }

    @javafx.fxml.FXML
    public void backOA(ActionEvent actionEvent) throws IOException {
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
