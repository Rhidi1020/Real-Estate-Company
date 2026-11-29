package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class LegalAgreement implements Serializable {
    private String agreementId;
    private String propertyId;
    private String agreementType;
    private String partyName;
    private double agreementAmount;
    private int leaseDurationMonths;
    private LocalDate agreementDate;
    private String agreementStatus;

    public LegalAgreement(String agreementId, String propertyId, String agreementType, String partyName, double agreementAmount, int leaseDurationMonths, LocalDate agreementDate, String agreementStatus) {
        this.agreementId = agreementId;
        this.propertyId = propertyId;
        this.agreementType = agreementType;
        this.partyName = partyName;
        this.agreementAmount = agreementAmount;
        this.leaseDurationMonths = leaseDurationMonths;
        this.agreementDate = agreementDate;
        this.agreementStatus = agreementStatus;
    }

    public String getAgreementId() {
        return agreementId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getAgreementType() {
        return agreementType;
    }

    public String getPartyName() {
        return partyName;
    }

    public double getAgreementAmount() {
        return agreementAmount;
    }

    public int getLeaseDurationMonths() {
        return leaseDurationMonths;
    }

    public LocalDate getAgreementDate() {
        return agreementDate;
    }

    public String getAgreementStatus() {
        return agreementStatus;
    }

    public void setAgreementId(String agreementId) {
        this.agreementId = agreementId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setAgreementType(String agreementType) {
        this.agreementType = agreementType;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public void setAgreementAmount(double agreementAmount) {
        this.agreementAmount = agreementAmount;
    }

    public void setLeaseDurationMonths(int leaseDurationMonths) {
        this.leaseDurationMonths = leaseDurationMonths;
    }

    public void setAgreementDate(LocalDate agreementDate) {
        this.agreementDate = agreementDate;
    }

    public void setAgreementStatus(String agreementStatus) {
        this.agreementStatus = agreementStatus;
    }


    @Override
    public String toString() {
        return new StringJoiner(", ", LegalAgreement.class.getSimpleName() + "[", "]")
                .add("agreementId='" + getAgreementId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("agreementType='" + getAgreementType() + "'")
                .add("partyName='" + getPartyName() + "'")
                .add("agreementAmount=" + getAgreementAmount())
                .add("leaseDurationMonths=" + getLeaseDurationMonths())
                .add("agreementDate=" + getAgreementDate())
                .add("agreementStatus='" + getAgreementStatus() + "'")
                .toString();
    }
}
