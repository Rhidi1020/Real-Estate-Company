package com.example.realestatecompany.Rhidi;

import java.time.LocalDate;

public class TrackCompanyExpenses {
    private int expensesId;
    private String expensesCategory;
    private LocalDate expensesDate;
    private Float amount;

    public TrackCompanyExpenses(int expensesId, String expensesCategory, LocalDate expensesDate, Float amount) {
        this.expensesId = expensesId;
        this.expensesCategory = expensesCategory;
        this.expensesDate = expensesDate;
        this.amount = amount;
    }

    public int getExpensesId() {
        return expensesId;
    }

    public void setExpensesId(int expensesId) {
        this.expensesId = expensesId;
    }

    public String getExpensesCategory() {
        return expensesCategory;
    }

    public void setExpensesCategory(String expensesCategory) {
        this.expensesCategory = expensesCategory;
    }

    public LocalDate getExpensesDate() {
        return expensesDate;
    }

    public void setExpensesDate(LocalDate expensesDate) {
        this.expensesDate = expensesDate;
    }

    public Float getAmount() {
        return amount;
    }

    public void setAmount(Float amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "TrackCompanyExpenses{" +
                "expensesId=" + expensesId +
                ", expensesCategory='" + expensesCategory + '\'' +
                ", expensesDate=" + expensesDate +
                ", amount=" + amount +
                '}';
    }
}
