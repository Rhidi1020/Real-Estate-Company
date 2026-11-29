package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class OwnershipRecord implements Serializable {
    private String recordId;
    private String propertyId;
    private String ownerName;
    private String deedNumber;
    private String mutationNumber;
    private LocalDate verificationDate;
    private String titleStatus;

    public OwnershipRecord(String recordId, String propertyId, String ownerName, String deedNumber, String mutationNumber, LocalDate verificationDate, String titleStatus) {
        this.recordId = recordId;
        this.propertyId = propertyId;
        this.ownerName = ownerName;
        this.deedNumber = deedNumber;
        this.mutationNumber = mutationNumber;
        this.verificationDate = verificationDate;
        this.titleStatus = titleStatus;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getDeedNumber() {
        return deedNumber;
    }

    public String getMutationNumber() {
        return mutationNumber;
    }

    public LocalDate getVerificationDate() {
        return verificationDate;
    }

    public String getTitleStatus() {
        return titleStatus;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public void setDeedNumber(String deedNumber) {
        this.deedNumber = deedNumber;
    }

    public void setMutationNumber(String mutationNumber) {
        this.mutationNumber = mutationNumber;
    }

    public void setVerificationDate(LocalDate verificationDate) {
        this.verificationDate = verificationDate;
    }

    public void setTitleStatus(String titleStatus) {
        this.titleStatus = titleStatus;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", OwnershipRecord.class.getSimpleName() + "[", "]")
                .add("recordId='" + getRecordId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("ownerName='" + getOwnerName() + "'")
                .add("deedNumber='" + getDeedNumber() + "'")
                .add("mutationNumber='" + getMutationNumber() + "'")
                .add("verificationDate=" + getVerificationDate())
                .add("titleStatus='" + getTitleStatus() + "'")
                .toString();
    }
}
