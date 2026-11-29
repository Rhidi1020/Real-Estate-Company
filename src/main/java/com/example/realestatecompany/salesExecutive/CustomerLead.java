package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.util.StringJoiner;

public class CustomerLead implements Serializable {
    private String leadId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private String customerAddress;
    private double budget;
    private String preferredLocation;
    private String status;

    public CustomerLead(double budget, String customerAddress, String customerEmail, String customerName, String customerPhone, String leadId, String preferredLocation, String status) {
        this.budget = budget;
        this.customerAddress = customerAddress;
        this.customerEmail = customerEmail;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.leadId = leadId;
        this.preferredLocation = preferredLocation;
        this.status = status;
    }

    public double getBudget() {
        return budget;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getLeadId() {
        return leadId;
    }

    public String getPreferredLocation() {
        return preferredLocation;
    }

    public String getStatus() {
        return status;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setLeadId(String leadId) {
        this.leadId = leadId;
    }

    public void setPreferredLocation(String preferredLocation) {
        this.preferredLocation = preferredLocation;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", CustomerLead.class.getSimpleName() + "[", "]")
                .add("budget=" + getBudget())
                .add("customerAddress='" + getCustomerAddress() + "'")
                .add("customerEmail='" + getCustomerEmail() + "'")
                .add("customerName='" + getCustomerName() + "'")
                .add("customerPhone='" + getCustomerPhone() + "'")
                .add("leadId='" + getLeadId() + "'")
                .add("preferredLocation='" + getPreferredLocation() + "'")
                .add("status='" + getStatus() + "'")
                .toString();
    }
}
