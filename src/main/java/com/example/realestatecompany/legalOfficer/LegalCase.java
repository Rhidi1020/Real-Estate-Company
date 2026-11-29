package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class LegalCase implements Serializable {
    private String caseId;
    private String propertyId;
    private String caseType;
    private String priority;
    private LocalDate filedDate;
    private String description;
    private String caseStatus;
    private String resolutionNote;

    public LegalCase(String caseId, String propertyId, String caseType, String priority, LocalDate filedDate, String description, String caseStatus, String resolutionNote) {
        this.caseId = caseId;
        this.propertyId = propertyId;
        this.caseType = caseType;
        this.priority = priority;
        this.filedDate = filedDate;
        this.description = description;
        this.caseStatus = caseStatus;
        this.resolutionNote = resolutionNote;
    }

    public String getCaseId() {
        return caseId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getCaseType() {
        return caseType;
    }

    public String getPriority() {
        return priority;
    }

    public LocalDate getFiledDate() {
        return filedDate;
    }

    public String getDescription() {
        return description;
    }

    public String getCaseStatus() {
        return caseStatus;
    }

    public String getResolutionNote() {
        return resolutionNote;
    }

    public void setCaseId(String caseId) {
        this.caseId = caseId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setCaseType(String caseType) {
        this.caseType = caseType;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setFiledDate(LocalDate filedDate) {
        this.filedDate = filedDate;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCaseStatus(String caseStatus) {
        this.caseStatus = caseStatus;
    }

    public void setResolutionNote(String resolutionNote) {
        this.resolutionNote = resolutionNote;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", LegalCase.class.getSimpleName() + "[", "]")
                .add("caseId='" + getCaseId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("caseType='" + getCaseType() + "'")
                .add("priority='" + getPriority() + "'")
                .add("filedDate=" + getFiledDate())
                .add("description='" + getDescription() + "'")
                .add("caseStatus='" + getCaseStatus() + "'")
                .add("resolutionNote='" + getResolutionNote() + "'")
                .toString();
    }
}
