package com.example.realestatecompany.Rhidi;

import java.time.LocalDate;

public class VerifyTransaction {
    private int transactionId, clientId;
    private String paymentMethod;
    private String status;
    private LocalDate transactionDate;

    public VerifyTransaction(int transactionId, int clientId, String paymentMethod, String status, LocalDate transactionDate) {
        this.transactionId = transactionId;
        this.clientId = clientId;
        this.paymentMethod = paymentMethod;
        this.status = status;
        this.transactionDate = transactionDate;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    @Override
    public String toString() {
        return "VerifyTransaction{" +
                "transactionId=" + transactionId +
                ", clientId=" + clientId +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", status='" + status + '\'' +
                ", transactionDate=" + transactionDate +
                '}';
    }
}
