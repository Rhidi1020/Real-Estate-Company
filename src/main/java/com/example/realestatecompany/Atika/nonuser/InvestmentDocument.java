package com.example.realestatecompany.Atika.nonuser;

public class InvestmentDocument {
    private final String documentId;

    private String investorId;
    private String documentName;
    private String documentType;
    private String fileLocation;
    private String uploadDate;
    private String status;

    public InvestmentDocument(String documentId, String investorId, String documentName, String documentType, String fileLocation, String uploadDate, String status) {
        this.documentId = documentId;
        this.investorId = investorId;
        this.documentName = documentName;
        this.documentType = documentType;
        this.fileLocation = fileLocation;
        this.uploadDate = uploadDate;
        this.status = status;
    }

    public String getDocumentId() {
        return documentId;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public String getFileLocation() {
        return fileLocation;
    }

    public void setFileLocation(String fileLocation) {
        this.fileLocation = fileLocation;
    }

    public String getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(String uploadDate) {
        this.uploadDate = uploadDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "InvestmentDocument{" +
                "documentId='" + documentId + '\'' +
                ", investorId='" + investorId + '\'' +
                ", documentName='" + documentName + '\'' +
                ", documentType='" + documentType + '\'' +
                ", fileLocation='" + fileLocation + '\'' +
                ", uploadDate='" + uploadDate + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
