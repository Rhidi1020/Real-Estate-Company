package com.example.realestatecompany.afia.model;
import java.io.Serializable;
import java.time.LocalDate;

public class Expense implements Serializable
{
    private String expenseId;
    private String projectId;
    private String category;
    private double amount;
    private LocalDate expenseDate;
    private String description;

    public Expense(String expenseId, String projectId, String category, double amount,
                   LocalDate expenseDate, String description)
    {
        this.expenseId = expenseId;
        this.projectId = projectId;
        this.category = category;
        this.amount = amount;
        this.expenseDate = expenseDate;
        this.description = description;
    }

    public String getExpenseId() {
        return expenseId;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public String getDescription() {
        return description;
    }

    public void setExpenseId(String expenseId) {
        this.expenseId = expenseId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
