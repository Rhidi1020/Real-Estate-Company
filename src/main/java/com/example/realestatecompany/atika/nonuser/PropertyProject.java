package com.example.realestatecompany.atika.nonuser;

public class PropertyProject {

    private final String propertyId;

    private String projectName;
    private String location;
    private String propertyType;
    private double price;
    private String availabilityStatus;
    private double minimumInvestment;
    private double expectedReturnRate;

    public PropertyProject(String propertyId, String projectName, String location, String propertyType, double price, String availabilityStatus, double minimumInvestment, double expectedReturnRate) {

        this.propertyId = propertyId;
        this.projectName = projectName;
        this.location = location;
        this.propertyType = propertyType;
        this.price = price;
        this.availabilityStatus = availabilityStatus;
        this.minimumInvestment = minimumInvestment;
        this.expectedReturnRate = expectedReturnRate;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public double getMinimumInvestment() {
        return minimumInvestment;
    }

    public void setMinimumInvestment(double minimumInvestment) {
        this.minimumInvestment = minimumInvestment;
    }

    public double getExpectedReturnRate() {
        return expectedReturnRate;
    }

    public void setExpectedReturnRate(double expectedReturnRate) {
        this.expectedReturnRate = expectedReturnRate;
    }

    @Override
    public String toString() {
        return "PropertyProject{" +
                "propertyId='" + propertyId + '\'' +
                ", projectName='" + projectName + '\'' +
                ", location='" + location + '\'' +
                ", propertyType='" + propertyType + '\'' +
                ", price=" + price +
                ", availabilityStatus='" + availabilityStatus + '\'' +
                ", minimumInvestment=" + minimumInvestment +
                ", expectedReturnRate=" + expectedReturnRate +
                '}';
    }
}