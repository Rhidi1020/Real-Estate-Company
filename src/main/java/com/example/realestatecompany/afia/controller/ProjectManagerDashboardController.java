
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.WindowHelper;
import javafx.event.ActionEvent;

import java.io.IOException;

public class ProjectManagerDashboardController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void registerProjectButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/register-project.fxml",
                "Register Project"
        );
    }

    @javafx.fxml.FXML
    public void defineProjectMilestonesButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/define-milestone.fxml",
                "Define Project Milestones"
        );
    }

    @javafx.fxml.FXML
    public void recordProjectProgressButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/record-progress.fxml",
                "Record Project Progress"
        );
    }

    @javafx.fxml.FXML
    public void createMaterialRequirementRequestButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/create-material-requirement-request.fxml",
                "Create Material Requirement Request"
        );
    }

    @javafx.fxml.FXML
    public void recordProjectIssueButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/record-issue.fxml",
                "Record Project Issue"
        );
    }

    @javafx.fxml.FXML
    public void logBudgetExpenseButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/log-budget-expense.fxml",
                "Log a Budget Expense"
        );
    }

    @javafx.fxml.FXML
    public void reportProjectDelayButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/report-project-delay.fxml",
                "Report Project Delay"
        );
    }

    @javafx.fxml.FXML
    public void reviewApproveMaterialQuotationButtonOnAction(ActionEvent actionEvent) throws IOException {
        WindowHelper.newWindow(
                "/com/example/realestatecompany/afia/project_manager/review-approve-material-quotation.fxml",
                "Review and Approve Material Quotation"
        );
    }
}
