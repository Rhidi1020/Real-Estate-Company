package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class SiteVisit implements Serializable {
    private String visitId;
    private String customerName;
    private String customerPhone;
    private String propertyId;
    private LocalDate visitDate;
    private String visitTime;
    private String visitStatus;
    private String feedback;

    public SiteVisit(String customerName, String customerPhone, String feedback, String propertyId, LocalDate visitDate, String visitId, String visitStatus, String visitTime) {
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.feedback = feedback;
        this.propertyId = propertyId;
        this.visitDate = visitDate;
        this.visitId = visitId;
        this.visitStatus = visitStatus;
        this.visitTime = visitTime;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getFeedback() {
        return feedback;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public String getVisitId() {
        return visitId;
    }

    public String getVisitStatus() {
        return visitStatus;
    }

    public String getVisitTime() {
        return visitTime;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public void setVisitId(String visitId) {
        this.visitId = visitId;
    }

    public void setVisitStatus(String visitStatus) {
        this.visitStatus = visitStatus;
    }

    public void setVisitTime(String visitTime) {
        this.visitTime = visitTime;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", SiteVisit.class.getSimpleName() + "[", "]")
                .add("customerName='" + getCustomerName() + "'")
                .add("customerPhone='" + getCustomerPhone() + "'")
                .add("feedback='" + getFeedback() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("visitDate=" + getVisitDate())
                .add("visitId='" + getVisitId() + "'")
                .add("visitStatus='" + getVisitStatus() + "'")
                .add("visitTime='" + getVisitTime() + "'")
                .toString();
    }
}
