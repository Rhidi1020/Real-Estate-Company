package com.example.realestatecompany.Atika.nonuser;

public class SiteVisitTransport {

    private final String arrangementId;

    private String customerId;
    private String transportId;
    private String receptionistId;
    private String propertyId;
    private String visitDate;
    private String pickupTime;
    private String pickupLocation;
    private int passengers;
    private String status;

    public SiteVisitTransport(String arrangementId, String customerId, String transportId, String receptionistId, String propertyId, String visitDate, String pickupTime, String pickupLocation, int passengers, String status) {
        this.arrangementId = arrangementId;
        this.customerId = customerId;
        this.transportId = transportId;
        this.receptionistId = receptionistId;
        this.propertyId = propertyId;
        this.visitDate = visitDate;
        this.pickupTime = pickupTime;
        this.pickupLocation = pickupLocation;
        this.passengers = passengers;
        this.status = status;
    }

    public String getArrangementId() {
        return arrangementId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getTransportId() {
        return transportId;
    }

    public void setTransportId(String transportId) {
        this.transportId = transportId;
    }

    public String getReceptionistId() {
        return receptionistId;
    }

    public void setReceptionistId(String receptionistId) {
        this.receptionistId = receptionistId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public String getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(String visitDate) {
        this.visitDate = visitDate;
    }

    public String getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(String pickupTime) {
        this.pickupTime = pickupTime;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SiteVisitTransport{" +
                "arrangementId='" + arrangementId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", transportId='" + transportId + '\'' +
                ", receptionistId='" + receptionistId + '\'' +
                ", propertyId='" + propertyId + '\'' +
                ", visitDate='" + visitDate + '\'' +
                ", pickupTime='" + pickupTime + '\'' +
                ", pickupLocation='" + pickupLocation + '\'' +
                ", passengers=" + passengers +
                ", status='" + status + '\'' +
                '}';
    }
}
