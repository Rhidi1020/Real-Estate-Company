package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class AuditLog implements Serializable {
    private String logId;
    private String propertyId;
    private LocalDate auditDate;
    private String auditArea;
    private String auditorName;
    private String complianceStatus;
    private String findings;

    public AuditLog(String logId, String propertyId, LocalDate auditDate, String auditArea, String auditorName, String complianceStatus, String findings) {
        this.logId = logId;
        this.propertyId = propertyId;
        this.auditDate = auditDate;
        this.auditArea = auditArea;
        this.auditorName = auditorName;
        this.complianceStatus = complianceStatus;
        this.findings = findings;
    }

    public String getLogId() {
        return logId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public LocalDate getAuditDate() {
        return auditDate;
    }

    public String getAuditArea() {
        return auditArea;
    }

    public String getAuditorName() {
        return auditorName;
    }

    public String getComplianceStatus() {
        return complianceStatus;
    }

    public String getFindings() {
        return findings;
    }

    public void setLogId(String logId) {
        this.logId = logId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setAuditDate(LocalDate auditDate) {
        this.auditDate = auditDate;
    }

    public void setAuditArea(String auditArea) {
        this.auditArea = auditArea;
    }

    public void setAuditorName(String auditorName) {
        this.auditorName = auditorName;
    }

    public void setComplianceStatus(String complianceStatus) {
        this.complianceStatus = complianceStatus;
    }

    public void setFindings(String findings) {
        this.findings = findings;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", AuditLog.class.getSimpleName() + "[", "]")
                .add("logId='" + getLogId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("auditDate=" + getAuditDate())
                .add("auditArea='" + getAuditArea() + "'")
                .add("auditorName='" + getAuditorName() + "'")
                .add("complianceStatus='" + getComplianceStatus() + "'")
                .add("findings='" + getFindings() + "'")
                .toString();
    }
}
