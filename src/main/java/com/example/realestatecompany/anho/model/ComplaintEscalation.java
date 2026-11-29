
package com.example.realestatecompany.anho.model;

import java.time.LocalDate;

public class ComplaintEscalation {
    private int escalationId;
    private int complaintId;
    private LocalDate escalationDate;
    private String reason;
    private String department;

    public ComplaintEscalation(int escalationId, int complaintId, LocalDate escalationDate, String reason, String department) {
        this.escalationId = escalationId;
        this.complaintId = complaintId;
        this.escalationDate = escalationDate;
        this.reason = reason;
        this.department = department;
    }

    public ComplaintEscalation() {
    }

    public int getEscalationId() {
        return escalationId;
    }

    public void setEscalationId(int escalationId) {
        this.escalationId = escalationId;
    }

    public int getComplaintId() {
        return complaintId;
    }

    public void setComplaintId(int complaintId) {
        this.complaintId = complaintId;
    }

    public LocalDate getEscalationDate() {
        return escalationDate;
    }

    public void setEscalationDate(LocalDate escalationDate) {
        this.escalationDate = escalationDate;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "ComplaintEscalation{" +
                "escalationId=" + escalationId +
                ", complaintId=" + complaintId +
                ", escalationDate=" + escalationDate +
                ", reason='" + reason + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

    public void escalateComplaint() {
    }

    public void selectDepartment() {
    }
}
