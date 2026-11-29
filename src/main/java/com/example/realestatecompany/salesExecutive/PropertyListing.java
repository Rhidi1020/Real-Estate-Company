package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.util.StringJoiner;

public class PropertyListing implements Serializable {
    private String propertyName;
    private String propertyId;
    private String propertyDescription;
    private String propertyType;
    private String location;
    private double price;
    private double areaSqFt;
    private String availabilityStatus;

    public PropertyListing(double areaSqFt, String availabilityStatus, String location, double price, String propertyDescription, String propertyId, String propertyName, String propertyType) {
        this.areaSqFt = areaSqFt;
        this.availabilityStatus = availabilityStatus;
        this.location = location;
        this.price = price;
        this.propertyDescription = propertyDescription;
        this.propertyId = propertyId;
        this.propertyName = propertyName;
        this.propertyType = propertyType;
    }

    public double getAreaSqFt() {
        return areaSqFt;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public String getLocation() {
        return location;
    }

    public double getPrice() {
        return price;
    }

    public String getPropertyDescription() {
        return propertyDescription;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setAreaSqFt(double areaSqFt) {
        this.areaSqFt = areaSqFt;
    }

    public void setAvailabilityStatus(String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setPropertyDescription(String propertyDescription) {
        this.propertyDescription = propertyDescription;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getPropertyType() {
        return propertyType;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", PropertyListing.class.getSimpleName() + "[", "]")
                .add("areaSqFt=" + getAreaSqFt())
                .add("availabilityStatus='" + getAvailabilityStatus() + "'")
                .add("location='" + getLocation() + "'")
                .add("price=" + getPrice())
                .add("propertyDescription='" + getPropertyDescription() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("propertyName='" + getPropertyName() + "'")
                .add("propertyType='" + getPropertyType() + "'")
                .toString();
    }
}
