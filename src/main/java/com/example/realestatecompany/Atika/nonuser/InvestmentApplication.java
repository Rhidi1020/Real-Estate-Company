package com.example.realestatecompany.Atika.nonuser;

public class InvestmentApplication {
    private final String applicationId;

    private String investorId;
    private String projectId;
    private double amount;
    private String investmentType;
    private String applicationDate;
    private String status;
    private String notes;

    public InvestmentApplication(String applicationId, String investorId, String projectId, double amount, String investmentType, String applicationDate, String status, String notes) {
        this.applicationId = applicationId;
        this.investorId = investorId;
        this.projectId = projectId;
        this.amount = amount;
        this.investmentType = investmentType;
        this.applicationDate = applicationDate;
        this.status = status;
        this.notes = notes;
    }

    public String getApplicationId() {
        return applicationId;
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

    public String getInvestmentType() {
        return investmentType;
    }

    public void setInvestmentType(String investmentType) {
        this.investmentType = investmentType;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(String applicationDate) {
        this.applicationDate = applicationDate;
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
        return "InvestmentApplication{" +
                "applicationId='" + applicationId + '\'' +
                ", investorId='" + investorId + '\'' +
                ", projectId='" + projectId + '\'' +
                ", amount=" + amount +
                ", investmentType='" + investmentType + '\'' +
                ", applicationDate='" + applicationDate + '\'' +
                ", status='" + status + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
