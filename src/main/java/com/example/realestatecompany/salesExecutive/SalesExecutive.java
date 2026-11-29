package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.util.StringJoiner;

public class SalesExecutive implements Serializable {
    private String executiveId;
    private String name;
    private String mail;
    private String phone;
    private String address;
    private String assignedZone;
    private double salesTarget;
    private String status;

    public SalesExecutive(String address, String assignedZone, String executiveId, String mail, String name, String phone, double salesTarget, String status) {
        this.address = address;
        this.assignedZone = assignedZone;
        this.executiveId = executiveId;
        this.mail = mail;
        this.name = name;
        this.phone = phone;
        this.salesTarget = salesTarget;
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public String getAssignedZone() {
        return assignedZone;
    }

    public String getExecutiveId() {
        return executiveId;
    }

    public String getMail() {
        return mail;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getSalesTarget() {
        return salesTarget;
    }

    public String getStatus() {
        return status;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAssignedZone(String assignedZone) {
        this.assignedZone = assignedZone;
    }

    public void setExecutiveId(String executiveId) {
        this.executiveId = executiveId;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setSalesTarget(double salesTarget) {
        this.salesTarget = salesTarget;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", SalesExecutive.class.getSimpleName() + "[", "]")
                .add("address='" + getAddress() + "'")
                .add("assignedZone='" + getAssignedZone() + "'")
                .add("executiveId='" + getExecutiveId() + "'")
                .add("mail='" + getMail() + "'")
                .add("name='" + getName() + "'")
                .add("phone='" + getPhone() + "'")
                .add("salesTarget=" + getSalesTarget())
                .add("status='" + getStatus() + "'")
                .toString();
    }

    public void manageCustomerLeads() {
        System.out.println("Managing and updating customer lead profiles and preferences.");
    }

    public void searchAndMatchProperties() {
        System.out.println("Searching and matching available properties for buyers.");
    }

    public void handleCustomerInquiries() {
        System.out.println("Logging and responding to customer inquiries.");
    }

    public void createPromotionalAd() {
        System.out.println("Creating and publishing promotional advertisements.");
    }

    public void managePropertyListings() {
        System.out.println("Managing property listings, pricing, and descriptions.");
    }

    public void scheduleSiteVisit() {
        System.out.println("Scheduling customer property site visits and logging outcomes.");
    }

    public void trackAdEngagement() {
        System.out.println("Tracking and analyzing customer engagement on ads.");
    }

    public void recordConfirmedSale() {
        System.out.println("Recording confirmed property sales and generating statements.");
    }
}
