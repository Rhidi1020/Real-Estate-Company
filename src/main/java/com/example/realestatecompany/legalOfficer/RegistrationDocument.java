package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class RegistrationDocument implements Serializable {
    private String registrationId;
    private String propertyId;
    private String buyerName;
    private String subRegistryOffice;
    private double deedValue;
    private double registrationFee;
    private LocalDate submissionDate;
    private String registrationStatus;

    public RegistrationDocument(String registrationId, String propertyId, String buyerName, String subRegistryOffice, double deedValue, double registrationFee, LocalDate submissionDate, String registrationStatus) {
        this.registrationId = registrationId;
        this.propertyId = propertyId;
        this.buyerName = buyerName;
        this.subRegistryOffice = subRegistryOffice;
        this.deedValue = deedValue;
        this.registrationFee = registrationFee;
        this.submissionDate = submissionDate;
        this.registrationStatus = registrationStatus;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getSubRegistryOffice() {
        return subRegistryOffice;
    }

    public double getDeedValue() {
        return deedValue;
    }

    public double getRegistrationFee() {
        return registrationFee;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public String getRegistrationStatus() {
        return registrationStatus;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public void setSubRegistryOffice(String subRegistryOffice) {
        this.subRegistryOffice = subRegistryOffice;
    }

    public void setDeedValue(double deedValue) {
        this.deedValue = deedValue;
    }

    public void setRegistrationFee(double registrationFee) {
        this.registrationFee = registrationFee;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public void setRegistrationStatus(String registrationStatus) {
        this.registrationStatus = registrationStatus;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", RegistrationDocument.class.getSimpleName() + "[", "]")
                .add("registrationId='" + getRegistrationId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("buyerName='" + getBuyerName() + "'")
                .add("subRegistryOffice='" + getSubRegistryOffice() + "'")
                .add("deedValue=" + getDeedValue())
                .add("registrationFee=" + getRegistrationFee())
                .add("submissionDate=" + getSubmissionDate())
                .add("registrationStatus='" + getRegistrationStatus() + "'")
                .toString();
    }
}
