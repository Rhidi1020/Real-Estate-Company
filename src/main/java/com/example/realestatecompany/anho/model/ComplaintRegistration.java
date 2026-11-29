package com.example.realestatecompany.anho.model;

public class ComplaintRegistration {
    private String complaintDetails;
    private String category;
    private int propertyId;
    private int clientId;

    public ComplaintRegistration(String complaintDetails, String category, int propertyId, int clientId) {
        this.complaintDetails = complaintDetails;
        this.category = category;
        this.propertyId = propertyId;
        this.clientId = clientId;
    }

    public ComplaintRegistration() {
    }

    public int getClientId() {
        return clientId;
    }

    public void setClientId(int clientId) {
        this.clientId = clientId;
    }

    public String getComplaintDetails() {
        return complaintDetails;
    }

    public void setComplaintDetails(String complaintDetails) {
        this.complaintDetails = complaintDetails;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(int propertyId) {
        this.propertyId = propertyId;
    }

    @Override
    public String toString() {
        return "ComplaintRegistration{" +
                "complaintDetails='" + complaintDetails + '\'' +
                ", category='" + category + '\'' +
                ", propertyId=" + propertyId +
                ", clientId=" + clientId +
                '}';
    }

    public void registerComplaint() {
    }

    public void validateComplaint() {
    }
}
