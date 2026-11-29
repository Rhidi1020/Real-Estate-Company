package com.example.realestatecompany.Atika.nonuser;

public class InvestmentTransaction {
    private final String transactionId;

    private String investorId;
    private String projectId;
    private String transactionType;
    private double amount;
    private String paymentDate;
    private String paymentMethod;
    private String referenceNumber;
    private String notes;

    public InvestmentTransaction(String transactionId, String investorId, String projectId, String transactionType, double amount, String paymentDate, String paymentMethod, String referenceNumber, String notes) {
        this.transactionId = transactionId;
        this.investorId = investorId;
        this.projectId = projectId;
        this.transactionType = transactionType;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.referenceNumber = referenceNumber;
        this.notes = notes;
    }

    public String getTransactionId() {
        return transactionId;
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

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return "InvestmentTransaction{" +
                "transactionId='" + transactionId + '\'' +
                ", investorId='" + investorId + '\'' +
                ", projectId='" + projectId + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", paymentDate='" + paymentDate + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", referenceNumber='" + referenceNumber + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
