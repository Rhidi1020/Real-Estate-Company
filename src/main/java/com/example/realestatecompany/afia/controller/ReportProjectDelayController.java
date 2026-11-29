
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Project;
import com.example.realestatecompany.afia.model.ProjectDelay;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class ReportProjectDelayController {

    @FXML
    private Label plannedDelayedCompletionDateLabel;

    @FXML
    private TextArea delayReasonTextArea;

    @FXML
    private ComboBox<String> projectComboBox;

    @FXML
    private DatePicker revisedCompletionDatePicker;

    private ArrayList<Project> projectList = new ArrayList<>();
    private ArrayList<ProjectDelay> delayList = new ArrayList<>();

    @FXML
    public void initialize() {
        loadProjects();
        loadDelays();

        for (Project project : projectList) {
            projectComboBox.getItems().add(
                    project.getProjectId() + " - " + project.getName()
            );
        }

        projectComboBox.setOnAction(event -> showCompletionDate());
    }

    private void loadProjects() {
        File file = new File("Project.bin");

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                Project project = (Project) ois.readObject();
                projectList.add(project);
            }
        } catch (EOFException e) {
        } catch (IOException | ClassNotFoundException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load projects.");
        }
    }

    private void loadDelays() {
        File file = new File("ProjectDelay.bin");

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                ProjectDelay delay = (ProjectDelay) ois.readObject();
                delayList.add(delay);
            }
        } catch (EOFException e) {

        } catch (IOException | ClassNotFoundException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to load delay reports.");
        }
    }

    private void showCompletionDate() {
        String selectedProject = projectComboBox.getValue();

        if (selectedProject == null) {
            plannedDelayedCompletionDateLabel.setText("Planned Completion Date:");
            return;
        }

        String projectId = selectedProject.split(" - ")[0];
        Project selectedProjectObject = null;

        for (Project project : projectList) {
            if (project.getProjectId().equals(projectId)) {
                selectedProjectObject = project;
                break;
            }
        }

        if (selectedProjectObject == null) {
            return;
        }

        ProjectDelay latestDelay = getLatestDelay(projectId);

        if (latestDelay == null) {
            plannedDelayedCompletionDateLabel.setText(
                    "Planned Completion Date: " +
                            selectedProjectObject.getPlannedCompletionDate()
            );
        } else {
            plannedDelayedCompletionDateLabel.setText(
                    "Revised Completion Date: " +
                            latestDelay.getRevisedCompletionDate() +
                            "\nOriginal Completion Date: " +
                            selectedProjectObject.getPlannedCompletionDate()
            );
        }
    }

    @FXML
    public void submitDelayReportButtonOnAction(ActionEvent actionEvent) {
        String selectedProject = projectComboBox.getValue();
        String reason = delayReasonTextArea.getText().trim();
        LocalDate revisedDate = revisedCompletionDatePicker.getValue();

        if (selectedProject == null) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please select a project.");
            return;
        }

        if (reason.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please enter the delay reason.");
            return;
        }

        if (revisedDate == null) {
            showAlert(Alert.AlertType.ERROR, "Invalid Input", "Please select a revised completion date.");
            return;
        }

        String projectId = selectedProject.split(" - ")[0];
        Project selectedProjectObject = null;

        for (Project project : projectList) {
            if (project.getProjectId().equals(projectId)) {
                selectedProjectObject = project;
                break;
            }
        }

        if (selectedProjectObject == null) {
            showAlert(Alert.AlertType.ERROR, "Error", "Project not found.");
            return;
        }

        ProjectDelay latestDelay = getLatestDelay(projectId);

        LocalDate previousDate = selectedProjectObject.getPlannedCompletionDate();

        if (latestDelay != null) {
            previousDate = latestDelay.getRevisedCompletionDate();
        }

        if (!revisedDate.isAfter(previousDate)) {
            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Date",
                    "The revised completion date must be later than the current completion date."
            );
            return;
        }

        long delayDays = ChronoUnit.DAYS.between(previousDate, revisedDate);

        String delayId = "DLY-" + (delayList.size() + 1);

        ProjectDelay delay = new ProjectDelay(
                delayId,
                projectId,
                reason,
                revisedDate,
                delayDays
        );

        File file = new File("ProjectDelay.bin");

        try (FileOutputStream fos = new FileOutputStream(file, true);
             ObjectOutputStream oos = file.length() == 0
                     ? new ObjectOutputStream(fos)
                     : new AppendableObjectOutputStream(fos)) {

            oos.writeObject(delay);
            delayList.add(delay);

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Success",
                    "Delay report submitted successfully."
            );

            showCompletionDate();
            delayReasonTextArea.clear();
            revisedCompletionDatePicker.setValue(null);

        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Unable to save the delay report.");
        }
    }

    private ProjectDelay getLatestDelay(String projectId) {
        ProjectDelay latestDelay = null;

        for (ProjectDelay delay : delayList) {
            if (delay.getProjectId().equals(projectId)) {
                if (latestDelay == null ||
                        delay.getRevisedCompletionDate().isAfter(latestDelay.getRevisedCompletionDate())) {
                    latestDelay = delay;
                }
            }
        }

        return latestDelay;
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
