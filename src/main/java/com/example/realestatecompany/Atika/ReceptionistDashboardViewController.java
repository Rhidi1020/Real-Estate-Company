package com.example.realestatecompany.Atika;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class ReceptionistDashboardViewController {

    private void openPage(ActionEvent event, String fileName) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/realestatecompany/Atika/" + fileName
                    )
            );

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegisterCustomerInquiryButton(ActionEvent event) {
        openPage(event, "RegisterCustomerinquiry.fxml");
    }

    @FXML
    private void handleMeetingRoomManagementButton(ActionEvent event) {
        openPage(event, "MeetingRoomManagement.fxml");
    }

    @FXML
    private void handleBookMeetingRoomButton(ActionEvent event) {
        openPage(event, "MeetingRoomBooking.fxml");
    }

    @FXML
    private void CancelRoomBookingButton(ActionEvent event) {
        openPage(event, "CancelMeetingRoomBooking.fxml");
    }

    @FXML
    private void handleBrokerAndAgentVisitRegisterButton(ActionEvent event) {
        openPage(event, "BrokerAgentVisitRegister.fxml");
    }

    @FXML
    private void handleTransportManagementButton(ActionEvent event) {
        openPage(event, "TransportManagement.fxml");
    }

    @FXML
    private void ArrangeSiteVisitTransportButton(ActionEvent event) {
        openPage(event, "ArrangeSiteVisitTransport.fxml");
    }

    @FXML
    private void handlePropertyEventManagementButton(ActionEvent event) {
        openPage(event, "PropertyEventManagement.fxml");
    }

    @FXML
    //private void handleReceptionistDashboardLogOutButton(ActionEvent event) {
       // openPage(event, "login-view.fxml");
    //}
    public void handleReceptionistDashboardLogOutButton(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/com/example/realestatecompany/Login-View.fxml"
                    )
            );

            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource())
                    .getScene()
                    .getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Login");
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}