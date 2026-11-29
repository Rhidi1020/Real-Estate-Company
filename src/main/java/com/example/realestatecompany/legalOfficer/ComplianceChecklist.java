package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class ComplianceChecklist implements Serializable {
    private String checklistId;
    private String propertyId;
    private LocalDate checkDate;
    private boolean rajukApproved;
    private boolean environmentalCleared;
    private boolean fireSafetyCleared;
    private boolean utilityApproved;
    private boolean taxCleared;
    private String certificateStatus;

    public ComplianceChecklist(String checklistId, String propertyId, LocalDate checkDate, boolean rajukApproved, boolean environmentalCleared, boolean fireSafetyCleared, boolean utilityApproved, boolean taxCleared, String certificateStatus) {
        this.checklistId = checklistId;
        this.propertyId = propertyId;
        this.checkDate = checkDate;
        this.rajukApproved = rajukApproved;
        this.environmentalCleared = environmentalCleared;
        this.fireSafetyCleared = fireSafetyCleared;
        this.utilityApproved = utilityApproved;
        this.taxCleared = taxCleared;
        this.certificateStatus = certificateStatus;
    }

    public String getChecklistId() {
        return checklistId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public LocalDate getCheckDate() {
        return checkDate;
    }

    public boolean isRajukApproved() {
        return rajukApproved;
    }

    public boolean isEnvironmentalCleared() {
        return environmentalCleared;
    }

    public boolean isFireSafetyCleared() {
        return fireSafetyCleared;
    }

    public boolean isUtilityApproved() {
        return utilityApproved;
    }

    public boolean isTaxCleared() {
        return taxCleared;
    }

    public String getCertificateStatus() {
        return certificateStatus;
    }

    public void setChecklistId(String checklistId) {
        this.checklistId = checklistId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setCheckDate(LocalDate checkDate) {
        this.checkDate = checkDate;
    }

    public void setRajukApproved(boolean rajukApproved) {
        this.rajukApproved = rajukApproved;
    }

    public void setEnvironmentalCleared(boolean environmentalCleared) {
        this.environmentalCleared = environmentalCleared;
    }

    public void setFireSafetyCleared(boolean fireSafetyCleared) {
        this.fireSafetyCleared = fireSafetyCleared;
    }

    public void setUtilityApproved(boolean utilityApproved) {
        this.utilityApproved = utilityApproved;
    }

    public void setTaxCleared(boolean taxCleared) {
        this.taxCleared = taxCleared;
    }

    public void setCertificateStatus(String certificateStatus) {
        this.certificateStatus = certificateStatus;
    }

    /** True only when every regulatory item on the checklist has been verified. */
    public boolean allChecksPassed() {
        return rajukApproved && environmentalCleared && fireSafetyCleared && utilityApproved && taxCleared;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", ComplianceChecklist.class.getSimpleName() + "[", "]")
                .add("checklistId='" + getChecklistId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("checkDate=" + getCheckDate())
                .add("rajukApproved=" + isRajukApproved())
                .add("environmentalCleared=" + isEnvironmentalCleared())
                .add("fireSafetyCleared=" + isFireSafetyCleared())
                .add("utilityApproved=" + isUtilityApproved())
                .add("taxCleared=" + isTaxCleared())
                .add("certificateStatus='" + getCertificateStatus() + "'")
                .toString();
    }
}
