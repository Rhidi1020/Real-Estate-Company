
package com.example.realestatecompany.afia.controller;

import com.example.realestatecompany.AppendableObjectOutputStream;
import com.example.realestatecompany.afia.model.Expense;
import com.example.realestatecompany.afia.model.Project;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class LogBudgetExpenseController {

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private Label remainingBudgetLabel;

    @FXML
    private DatePicker expenseDatePicker;

    @FXML
    private TextField amountTextField;

    @FXML
    private ComboBox<String> projectComboBox;

    @FXML
    private TextArea descriptionTextArea;

    private ArrayList<Project> projectList;
    private ArrayList<Expense> expenseList = new ArrayList<Expense>();

    Alert alert = new Alert(Alert.AlertType.ERROR);

    @FXML
    public void initialize() {

        projectList = new ArrayList<Project>();

        categoryComboBox.getItems().addAll(
                "Materials",
                "Labor",
                "Equipment",
                "Transportation",
                "Utilities",
                "Other"
        );

        File f = new File("Project.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        projectList.add((Project) ois.readObject());
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        for (Project p : projectList) {
            projectComboBox.getItems().add(
                    p.getProjectId() + " - " + p.getName()
            );
        }

        loadExpenses();

        remainingBudgetLabel.setText("Remaining Budget:");
    }

    private void loadExpenses() {
        File f = new File("Expense.bin");

        if (f.exists()) {
            try {
                FileInputStream fis = new FileInputStream(f);
                ObjectInputStream ois = new ObjectInputStream(fis);

                try {
                    while (true) {
                        expenseList.add((Expense) ois.readObject());
                    }
                } catch (EOFException e) {

                }

                ois.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private Project getSelectedProject() {
        String selectedProject = projectComboBox.getValue();

        for (Project p : projectList) {
            if ((p.getProjectId() + " - " + p.getName()).equals(selectedProject)) {
                return p;
            }
        }

        return null;
    }

    private double calculateTotalExpenses(String projectId) {
        double totalExpenses = 0;

        for (Expense expense : expenseList) {
            if (expense.getProjectId().equals(projectId)) {
                totalExpenses += expense.getAmount();
            }
        }

        return totalExpenses;
    }

    private void updateRemainingBudget() {
        Project selected = getSelectedProject();

        if (selected == null) {
            remainingBudgetLabel.setText("Remaining Budget:");
            return;
        }

        double totalExpenses =
                calculateTotalExpenses(selected.getProjectId());

        double remainingBudget =
                selected.calculateRemainingBudget(totalExpenses);

        remainingBudgetLabel.setText(
                "Remaining Budget: Tk " + String.format("%.2f", remainingBudget)
        );
    }

    @Deprecated
    public void projectComboBoxOnAction(ActionEvent actionEvent) {
        updateRemainingBudget();
    }

    @FXML
    public void logExpenseButtonOnAction(ActionEvent actionEvent) {

        if (projectComboBox.getValue() == null) {
            alert.setContentText("Please select a project.");
            alert.showAndWait();
            return;
        }

        if (categoryComboBox.getValue() == null) {
            alert.setContentText("Please select an expense category.");
            alert.showAndWait();
            return;
        }

        if (amountTextField.getText().trim().isEmpty()) {
            alert.setContentText("Please enter the expense amount.");
            alert.showAndWait();
            return;
        }

        double amount;

        try {
            amount = Double.parseDouble(amountTextField.getText().trim());

            if (amount <= 0) {
                alert.setContentText("Expense amount must be greater than zero.");
                alert.showAndWait();
                return;
            }

        } catch (NumberFormatException e) {
            alert.setContentText("Please enter a valid expense amount.");
            alert.showAndWait();
            return;
        }

        if (expenseDatePicker.getValue() == null) {
            alert.setContentText("Please select the expense date.");
            alert.showAndWait();
            return;
        }

        if (expenseDatePicker.getValue().isAfter(LocalDate.now())) {
            alert.setContentText("Expense date cannot be in the future.");
            alert.showAndWait();
            return;
        }

        if (descriptionTextArea.getText().trim().isEmpty()) {
            alert.setContentText("Please enter an expense description.");
            alert.showAndWait();
            return;
        }

        Project selected = getSelectedProject();

        double totalExpenses =
                calculateTotalExpenses(selected.getProjectId());

        double remainingBudget =
                selected.calculateRemainingBudget(totalExpenses);

        if (amount > remainingBudget) {
            alert.setContentText("Expense amount exceeds the remaining budget.");
            alert.showAndWait();
            return;
        }

        try {
            String expenseId = "EX-" + (expenseList.size() + 1);

            Expense newExpense = new Expense(
                    expenseId,
                    selected.getProjectId(),
                    categoryComboBox.getValue(),
                    amount,
                    expenseDatePicker.getValue(),
                    descriptionTextArea.getText().trim()
            );

            File f = new File("Expense.bin");

            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(newExpense);
            oos.close();

            expenseList.add(newExpense);

            updateRemainingBudget();

            Alert ok = new Alert(Alert.AlertType.INFORMATION);
            ok.setContentText("Expense recorded successfully.");
            ok.showAndWait();

            amountTextField.clear();
            categoryComboBox.setValue(null);
            expenseDatePicker.setValue(null);
            descriptionTextArea.clear();

        } catch (Exception e) {
            alert.setContentText("Something went wrong while saving the expense.");
            alert.showAndWait();
        }
    }
}
