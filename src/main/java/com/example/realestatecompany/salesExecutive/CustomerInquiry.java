package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.util.StringJoiner;

public class CustomerInquiry implements Serializable {
    private String inquiryId;
    private String customerId;
    private String customerName;
    private String contactInfo;
    private String propertyId;
    private String question;
    private String response;
    private String inquiryStatus;


    public CustomerInquiry(String contactInfo, String customerId, String customerName, String inquiryId, String inquiryStatus, String propertyId, String question, String response) {
        this.contactInfo = contactInfo;
        this.customerId = customerId;
        this.customerName = customerName;
        this.inquiryId = inquiryId;
        this.inquiryStatus = inquiryStatus;
        this.propertyId = propertyId;
        this.question = question;
        this.response = response;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getInquiryId() {
        return inquiryId;
    }

    public String getInquiryStatus() {
        return inquiryStatus;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getQuestion() {
        return question;
    }

    public String getResponse() {
        return response;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setInquiryId(String inquiryId) {
        this.inquiryId = inquiryId;
    }

    public void setInquiryStatus(String inquiryStatus) {
        this.inquiryStatus = inquiryStatus;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", CustomerInquiry.class.getSimpleName() + "[", "]")
                .add("contactInfo='" + getContactInfo() + "'")
                .add("customerId='" + getCustomerId() + "'")
                .add("customerName='" + getCustomerName() + "'")
                .add("inquiryId='" + getInquiryId() + "'")
                .add("inquiryStatus='" + getInquiryStatus() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("question='" + getQuestion() + "'")
                .add("response='" + getResponse() + "'")
                .toString();
    }
}
