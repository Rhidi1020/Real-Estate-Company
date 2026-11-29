package com.example.realestatecompany;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Optional;

/**
 * Shared helper used by every controller for scene navigation,
 * Alert popups, simple input checks and writing text statements.
 */
public class ViewUtil {

    /** Loads the given FXML file and shows it on the same window that fired the event. */
    public static void switchScene(ActionEvent event, String fxmlFile, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            showError("Navigation Error", "Could not open " + fxmlFile + "\n" + e.getMessage());
        }
    }

    public static void showError(String title, String message) {
        showAlert(Alert.AlertType.ERROR, title, message);
    }

    public static void showWarning(String title, String message) {
        showAlert(Alert.AlertType.WARNING, title, message);
    }

    public static void showInfo(String title, String message) {
        showAlert(Alert.AlertType.INFORMATION, title, message);
    }

    private static void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    /** Shows a Yes/Cancel confirmation and returns true if the user pressed OK. */
    public static boolean confirm(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    /** True when the text is null or only spaces. */
    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    /** Bangladeshi mobile format: 11 digits starting with 01. */
    public static boolean isValidPhone(String phone) {
        return phone != null && phone.trim().matches("01\\d{9}");
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.trim().matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$");
    }

    /** Writes a plain-text document (statement, certificate, report). Returns true on success. */
    public static boolean writeTextFile(String fileName, String content) {
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            return true;
        } catch (IOException e) {
            showError("File Error", "Could not write " + fileName + "\n" + e.getMessage());
            return false;
        }
    }
}
