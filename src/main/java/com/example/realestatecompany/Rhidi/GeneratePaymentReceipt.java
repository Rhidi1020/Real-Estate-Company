package com.example.realestatecompany.Rhidi;

import java.time.LocalDate;

public class GeneratePaymentReceipt {
    private int clientID, paymentID;
    private float amount;
    private String paymentMethodName;
    private LocalDate paymentDate;

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public int getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(int paymentID) {
        this.paymentID = paymentID;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "GeneratePaymentReceipt{" +
                "clientID=" + clientID +
                ", paymentID=" + paymentID +
                ", amount=" + amount +
                ", paymentMethodName='" + paymentMethodName + '\'' +
                ", paymentDate=" + paymentDate +
                '}';
    }

    public GeneratePaymentReceipt(int clientID, int paymentID, float amount, String paymentMethodName, LocalDate paymentDate) {
        this.clientID = clientID;
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethodName = paymentMethodName;
        this.paymentDate = paymentDate;


    }
}
