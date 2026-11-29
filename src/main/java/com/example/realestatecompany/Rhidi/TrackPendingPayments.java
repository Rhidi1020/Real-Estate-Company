package com.example.realestatecompany.Rhidi;

public class TrackPendingPayments {
    private String clientName;
    private int clientID;
    private float amount;
    private String paymentStatus;

    public TrackPendingPayments(String clientName, int clientID, float amount, String paymentStatus) {
        this.clientName = clientName;
        this.clientID = clientID;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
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

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    @Override
    public String toString() {
        return "TrackPendingPayments{" +
                "clientName='" + clientName + '\'' +
                ", clientID=" + clientID +
                ", amount=" + amount +
                ", paymentStatus='" + paymentStatus + '\'' +
                '}';
    }
}
