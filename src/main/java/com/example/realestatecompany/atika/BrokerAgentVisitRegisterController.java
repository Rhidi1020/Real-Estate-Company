package com.example.realestatecompany.atika;

import com.example.realestatecompany.atika.nonuser.BrokerAgent;
import com.example.realestatecompany.atika.nonuser.VisitRecord;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class BrokerAgentVisitRegisterController {

    @FXML
    private TextField NameTextField;

    @FXML
    private TextField phoneTextField;

    @FXML
    private TextField EmailTextField;

    @FXML
    private TextField NIDTextField;

    @FXML
    private ComboBox<String> AgentTypeComboBox;

    @FXML
    private TextField VisitPurposeTextField;

    @FXML
    private TextField ProjectTextField;

    @FXML
    private TextField MeetingPersonTextField;

    @FXML
    private DatePicker VisitDateDatePicker;

    @FXML
    private CheckBox OnVisitCheckBox;

    @FXML
    private TableView<VisitRecord> BrokerAgentVisitRegisterTableView;

    @FXML
    private TableColumn<VisitRecord, String> NameCol;

    @FXML
    private TableColumn<VisitRecord, String> AgencyCol;

    @FXML
    private TableColumn<VisitRecord, String> VisitDateCol;

    @FXML
    private TableColumn<VisitRecord, String> PurposeCol;

    @FXML
    private TableColumn<VisitRecord, String> StatusCol;

    @FXML
    private ComboBox<String> SearchAgentTypeComboBox;

    @FXML
    private CheckBox SearchOnVisitCheckBox;

    private ArrayList<BrokerAgent> agentList =
            new ArrayList<>();

    private static ArrayList<VisitRecord> visitList =
            new ArrayList<>();


    @FXML
    public void initialize() {

        AgentTypeComboBox.getItems().addAll(
                "Broker",
                "Agent"
        );

        SearchAgentTypeComboBox.getItems().addAll(
                "Broker",
                "Agent"
        );

        NameCol.setCellValueFactory(
                new PropertyValueFactory<>("agentName")
        );

        AgencyCol.setCellValueFactory(
                new PropertyValueFactory<>("agencyName")
        );

        VisitDateCol.setCellValueFactory(
                new PropertyValueFactory<>("visitDate")
        );

        PurposeCol.setCellValueFactory(
                new PropertyValueFactory<>("purpose")
        );

        StatusCol.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        BrokerAgentVisitRegisterTableView
                .getItems()
                .addAll(visitList);
    }


    @FXML
    public void HandleRegisterVistButton() {

        String name =
                NameTextField.getText();

        String phone =
                phoneTextField.getText();

        String email =
                EmailTextField.getText();

        String nid =
                NIDTextField.getText();

        String agentType =
                AgentTypeComboBox.getValue();

        String purpose =
                VisitPurposeTextField.getText();

        String project =
                ProjectTextField.getText();

        String meetingPerson =
                MeetingPersonTextField.getText();

        LocalDate visitDate =
                VisitDateDatePicker.getValue();


        if (name.isEmpty()
                || phone.isEmpty()
                || purpose.isEmpty()
                || project.isEmpty()
                || meetingPerson.isEmpty()
                || agentType == null
                || visitDate == null) {

            showMessage(
                    "Please fill all required fields."
            );

            return;
        }


        if (!phone.matches("\\d{11}")) {

            showMessage(
                    "Phone number must contain 11 digits."
            );

            return;
        }


        String agentId =
                "A" + (agentList.size() + 1);

        String visitId =
                "V" + (visitList.size() + 1);


        BrokerAgent agent =
                new BrokerAgent(
                        agentId,
                        name,
                        "Unknown Agency",
                        phone,
                        email,
                        nid,
                        agentType
                );


        String visitTime =
                LocalTime.now()
                        .format(
                                DateTimeFormatter.ofPattern("HH:mm")
                        );


        String status;

        if (OnVisitCheckBox.isSelected()) {

            status = "On Visit";

        } else {

            status = "Scheduled";
        }


        VisitRecord visit =
                new VisitRecord(
                        visitId,
                        agentId,
                        "R001",
                        name,
                        agent.getAgencyName(),
                        project,
                        visitDate.toString(),
                        visitTime,
                        purpose,
                        meetingPerson,
                        status
                );


        agentList.add(agent);

        visitList.add(visit);

        BrokerAgentVisitRegisterTableView
                .getItems()
                .add(visit);


        showMessage(
                "Broker Visit Registered Successfully.\n" +
                        "Visit ID: " + visitId
        );


        clearFields();
    }


    @FXML
    public void HandleSearchAgentButton() {

        String selectedType =
                SearchAgentTypeComboBox.getValue();

        boolean onVisit =
                SearchOnVisitCheckBox.isSelected();


        BrokerAgentVisitRegisterTableView
                .getItems()
                .clear();


        for (VisitRecord visit : visitList) {

            boolean typeMatches = true;

            boolean visitMatches = true;


            if (selectedType != null) {

                for (BrokerAgent agent : agentList) {

                    if (agent.getAgentId()
                            .equals(visit.getAgentId())) {

                        typeMatches =
                                agent.getAgentType()
                                        .equals(selectedType);

                        break;
                    }
                }
            }


            if (onVisit) {

                visitMatches =
                        visit.getStatus()
                                .equals("On Visit");
            }


            if (typeMatches && visitMatches) {

                BrokerAgentVisitRegisterTableView
                        .getItems()
                        .add(visit);
            }
        }


        if (BrokerAgentVisitRegisterTableView
                .getItems()
                .isEmpty()) {

            showMessage(
                    "No visit record found."
            );
        }
    }


    @FXML
    public void HandleUpdateStatusButton() {

        VisitRecord selectedVisit =
                BrokerAgentVisitRegisterTableView
                        .getSelectionModel()
                        .getSelectedItem();


        if (selectedVisit == null) {

            showMessage(
                    "Please select a visit first."
            );

            return;
        }


        if (selectedVisit.getStatus()
                .equals("Scheduled")) {

            selectedVisit.setStatus(
                    "On Visit"
            );

        } else if (selectedVisit.getStatus()
                .equals("On Visit")) {

            selectedVisit.setStatus(
                    "Completed"
            );

        } else {

            selectedVisit.setStatus(
                    "Scheduled"
            );
        }


        BrokerAgentVisitRegisterTableView
                .refresh();


        showMessage(
                "Visit status updated successfully."
        );
    }


    private void clearFields() {

        NameTextField.clear();

        phoneTextField.clear();

        EmailTextField.clear();

        NIDTextField.clear();

        VisitPurposeTextField.clear();

        ProjectTextField.clear();

        MeetingPersonTextField.clear();

        AgentTypeComboBox.setValue(null);

        VisitDateDatePicker.setValue(null);

        OnVisitCheckBox.setSelected(false);
    }


    private void showMessage(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(
                "Broker & Agent Visit"
        );

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}