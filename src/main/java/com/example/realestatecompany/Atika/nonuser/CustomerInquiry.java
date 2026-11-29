package com.example.realestatecompany.Atika.nonuser;

public class CustomerInquiry {

    private final String inquiryId;

    private String customerId;
    private String receptionistId;
    private String propertyId;
    private String source;
    private String propertyType;
    private String budgetRange;
    private String details;
    private String status;
    private String inquiryTime;

    public CustomerInquiry(String inquiryId, String customerId, String receptionistId, String propertyId, String source, String propertyType, String budgetRange, String details, String status, String inquiryTime) {
        this.inquiryId = inquiryId;
        this.customerId = customerId;
        this.receptionistId = receptionistId;
        this.propertyId = propertyId;
        this.source = source;
        this.propertyType = propertyType;
        this.budgetRange = budgetRange;
        this.details = details;
        this.status = status;
        this.inquiryTime = inquiryTime;
    }

    public String getInquiryId() {

        return inquiryId;
    }

    public String getCustomerId() {

        return customerId;
    }

    public void setCustomerId(String customerId) {

        this.customerId = customerId;
    }

    public String getReceptionistId() {

        return receptionistId;
    }

    public void setReceptionistId(String receptionistId) {

        this.receptionistId = receptionistId;
    }

    public String getPropertyId() {

        return propertyId;
    }

    public void setPropertyId(String propertyId) {

        this.propertyId = propertyId;
    }

    public String getSource() {

        return source;
    }

    public void setSource(String source) {

        this.source = source;
    }

    public String getPropertyType() {

        return propertyType;
    }

    public void setPropertyType(String propertyType) {

        this.propertyType = propertyType;
    }

    public String getBudgetRange() {

        return budgetRange;
    }

    public void setBudgetRange(String budgetRange) {

        this.budgetRange = budgetRange;
    }

    public String getDetails() {

        return details;
    }

    public void setDetails(String details) {

        this.details = details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getInquiryTime() {
        return inquiryTime;
    }

    public void setInquiryTime(String inquiryTime) {
        this.inquiryTime = inquiryTime;
    }

    @Override
    public String toString() {
        return "CustomerInquiry{" +
                "inquiryId='" + inquiryId + '\'' +
                ", customerId='" + customerId + '\'' +
                ", receptionistId='" + receptionistId + '\'' +
                ", propertyId='" + propertyId + '\'' +
                ", source='" + source + '\'' +
                ", propertyType='" + propertyType + '\'' +
                ", budgetRange='" + budgetRange + '\'' +
                ", details='" + details + '\'' +
                ", status='" + status + '\'' +
                ", inquiryTime='" + inquiryTime + '\'' +
                '}';
    }
}