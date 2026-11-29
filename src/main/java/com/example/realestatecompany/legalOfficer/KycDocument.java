package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class KycDocument implements Serializable {
    private String documentId;
    private String customerName;
    private String customerPhone;
    private String documentType;
    private String documentNumber;
    private LocalDate submissionDate;
    private String reviewStatus;
    private String remarks;

    public KycDocument(String documentId, String customerName, String customerPhone, String documentType, String documentNumber, LocalDate submissionDate, String reviewStatus, String remarks) {
        this.documentId = documentId;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.documentType = documentType;
        this.documentNumber = documentNumber;
        this.submissionDate = submissionDate;
        this.reviewStatus = reviewStatus;
        this.remarks = remarks;
    }

    public String getDocumentId() {
        return documentId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public String getDocumentType() {
        return documentType;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public void setSubmissionDate(LocalDate submissionDate) {
        this.submissionDate = submissionDate;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", KycDocument.class.getSimpleName() + "[", "]")
                .add("documentId='" + getDocumentId() + "'")
                .add("customerName='" + getCustomerName() + "'")
                .add("customerPhone='" + getCustomerPhone() + "'")
                .add("documentType='" + getDocumentType() + "'")
                .add("documentNumber='" + getDocumentNumber() + "'")
                .add("submissionDate=" + getSubmissionDate())
                .add("reviewStatus='" + getReviewStatus() + "'")
                .add("remarks='" + getRemarks() + "'")
                .toString();
    }
}
