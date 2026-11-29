package com.example.realestatecompany.Atika.nonuser;

public class InvestmentPerformance {
    private String projectId;
    private double investmentAmount;
    private String investmentDate;
    private double transactionAmount;
    private String portfolioStatus;

    public InvestmentPerformance(String projectId, double investmentAmount, String investmentDate, double transactionAmount, String portfolioStatus) {
        this.projectId = projectId;
        this.investmentAmount = investmentAmount;
        this.investmentDate = investmentDate;
        this.transactionAmount = transactionAmount;
        this.portfolioStatus = portfolioStatus;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public double getInvestmentAmount() {
        return investmentAmount;
    }

    public void setInvestmentAmount(double investmentAmount) {
        this.investmentAmount = investmentAmount;
    }

    public String getInvestmentDate() {
        return investmentDate;
    }

    public void setInvestmentDate(String investmentDate) {
        this.investmentDate = investmentDate;
    }

    public double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getPortfolioStatus() {
        return portfolioStatus;
    }

    public void setPortfolioStatus(String portfolioStatus) {
        this.portfolioStatus = portfolioStatus;
    }

    @Override
    public String toString() {
        return "InvestmentPerformance{" +
                "projectId='" + projectId + '\'' +
                ", investmentAmount=" + investmentAmount +
                ", investmentDate='" + investmentDate + '\'' +
                ", transactionAmount=" + transactionAmount +
                ", portfolioStatus='" + portfolioStatus + '\'' +
                '}';
    }
}
