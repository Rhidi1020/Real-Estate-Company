package com.example.realestatecompany.atika.nonuser;

public class VisitRecord {

    private final String visitId;

    private String agentId;
    private String receptionistId;
    private String agentName;
    private String agencyName;
    private String propertyId;
    private String visitDate;
    private String visitTime;
    private String purpose;
    private String meetingPerson;
    private String status;

    public VisitRecord(String visitId,
                       String agentId,
                       String receptionistId,
                       String agentName,
                       String agencyName,
                       String propertyId,
                       String visitDate,
                       String visitTime,
                       String purpose,
                       String meetingPerson,
                       String status) {

        this.visitId = visitId;
        this.agentId = agentId;
        this.receptionistId = receptionistId;
        this.agentName = agentName;
        this.agencyName = agencyName;
        this.propertyId = propertyId;
        this.visitDate = visitDate;
        this.visitTime = visitTime;
        this.purpose = purpose;
        this.meetingPerson = meetingPerson;
        this.status = status;
    }

    public String getVisitId() {
        return visitId;
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getReceptionistId() {
        return receptionistId;
    }

    public void setReceptionistId(String receptionistId) {
        this.receptionistId = receptionistId;
    }

    public String getAgentName() {
        return agentName;
    }

    public void setAgentName(String agentName) {
        this.agentName = agentName;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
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

    public String getVisitTime() {
        return visitTime;
    }

    public void setVisitTime(String visitTime) {
        this.visitTime = visitTime;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public String getMeetingPerson() {
        return meetingPerson;
    }

    public void setMeetingPerson(String meetingPerson) {
        this.meetingPerson = meetingPerson;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "VisitRecord{" +
                "visitId='" + visitId + '\'' +
                ", agentId='" + agentId + '\'' +
                ", receptionistId='" + receptionistId + '\'' +
                ", agentName='" + agentName + '\'' +
                ", agencyName='" + agencyName + '\'' +
                ", propertyId='" + propertyId + '\'' +
                ", visitDate='" + visitDate + '\'' +
                ", visitTime='" + visitTime + '\'' +
                ", purpose='" + purpose + '\'' +
                ", meetingPerson='" + meetingPerson + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}