package com.example.realestatecompany.Atika.nonuser;

public class InvestmentRequest {
    private final String requestId;
    private String investorId;
    private String investmentId;
    private String requestType;
    private String description;
    private String attachment;
    private String requestDate;
    private String status;

    public InvestmentRequest(String requestId, String investorId, String investmentId, String requestType, String description, String attachment, String requestDate, String status) {
        this.requestId = requestId;
        this.investorId = investorId;
        this.investmentId = investmentId;
        this.requestType = requestType;
        this.description = description;
        this.attachment = attachment;
        this.requestDate = requestDate;
        this.status = status;
    }

    public String getRequestId() {
        return requestId;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAttachment() {
        return attachment;
    }

    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "InvestmentRequest{" +
                "requestId='" + requestId + '\'' +
                ", investorId='" + investorId + '\'' +
                ", investmentId='" + investmentId + '\'' +
                ", requestType='" + requestType + '\'' +
                ", description='" + description + '\'' +
                ", attachment='" + attachment + '\'' +
                ", requestDate='" + requestDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
