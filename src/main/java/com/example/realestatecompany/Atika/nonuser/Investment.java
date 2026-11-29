package com.example.realestatecompany.Atika.nonuser;

public class Investment {
    private final String investmentId;

    private String investorId;
    private String projectId;
    private double amount;
    private String investmentDate;
    private String investmentType;
    private String status;
    private String notes;

    public Investment(String investmentId, String investorId, String projectId, double amount, String investmentDate, String investmentType, String status, String notes) {
        this.investmentId = investmentId;
        this.investorId = investorId;
        this.projectId = projectId;
        this.amount = amount;
        this.investmentDate = investmentDate;
        this.investmentType = investmentType;
        this.status = status;
        this.notes = notes;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getInvestmentDate() {
        return investmentDate;
    }

    public void setInvestmentDate(String investmentDate) {
        this.investmentDate = investmentDate;
    }

    public String getInvestmentType() {
        return investmentType;
    }

    public void setInvestmentType(String investmentType) {
        this.investmentType = investmentType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "Investment{" +
                "investmentId='" + investmentId + '\'' +
                ", investorId='" + investorId + '\'' +
                ", projectId='" + projectId + '\'' +
                ", amount=" + amount +
                ", investmentDate='" + investmentDate + '\'' +
                ", investmentType='" + investmentType + '\'' +
                ", status='" + status + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
