package com.example.realestatecompany.Rhidi;

import java.time.LocalDate;

public class RecordClientPayment {
    private String paymentMethodName;
    private int clientID;
    private float amount;
    private LocalDate paymentdate;

    public RecordClientPayment(String paymentMethodName, int clientID, float amount, LocalDate paymentdate) {
        this.paymentMethodName = paymentMethodName;
        this.clientID = clientID;
        this.amount = amount;
        this.paymentdate = paymentdate;
    }

    public String getPaymentMethodName() {
        return paymentMethodName;
    }

    public void setPaymentMethodName(String paymentMethodName) {
        this.paymentMethodName = paymentMethodName;
    }

    public int getClientID() {
        return clientID;
    }

    public void setClientID(int clientID) {
        this.clientID = clientID;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentdate() {
        return paymentdate;
    }

    public void setPaymentdate(LocalDate paymentdate) {
        this.paymentdate = paymentdate;
    }

    @Override
    public String toString() {
        return "RecordClientPayment{" +
                "paymentMethodName='" + paymentMethodName + '\'' +
                ", clientID=" + clientID +
                ", amount=" + amount +
                ", paymentdate=" + paymentdate +
                '}';
    }
}
