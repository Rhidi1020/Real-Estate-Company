package com.example.realestatecompany.legalOfficer;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class HandoverClearance implements Serializable {
    private String clearanceId;
    private String saleId;
    private String propertyId;
    private String buyerName;
    private LocalDate handoverDate;
    private boolean paymentCleared;
    private boolean possessionHanded;
    private boolean documentsDelivered;
    private String clearanceStatus;

    public HandoverClearance(String clearanceId, String saleId, String propertyId, String buyerName, LocalDate handoverDate, boolean paymentCleared, boolean possessionHanded, boolean documentsDelivered, String clearanceStatus) {
        this.clearanceId = clearanceId;
        this.saleId = saleId;
        this.propertyId = propertyId;
        this.buyerName = buyerName;
        this.handoverDate = handoverDate;
        this.paymentCleared = paymentCleared;
        this.possessionHanded = possessionHanded;
        this.documentsDelivered = documentsDelivered;
        this.clearanceStatus = clearanceStatus;
    }

    public String getClearanceId() {
        return clearanceId;
    }

    public String getSaleId() {
        return saleId;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public LocalDate getHandoverDate() {
        return handoverDate;
    }

    public boolean isPaymentCleared() {
        return paymentCleared;
    }

    public boolean isPossessionHanded() {
        return possessionHanded;
    }

    public boolean isDocumentsDelivered() {
        return documentsDelivered;
    }

    public String getClearanceStatus() {
        return clearanceStatus;
    }

    public void setClearanceId(String clearanceId) {
        this.clearanceId = clearanceId;
    }

    public void setSaleId(String saleId) {
        this.saleId = saleId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public void setHandoverDate(LocalDate handoverDate) {
        this.handoverDate = handoverDate;
    }

    public void setPaymentCleared(boolean paymentCleared) {
        this.paymentCleared = paymentCleared;
    }

    public void setPossessionHanded(boolean possessionHanded) {
        this.possessionHanded = possessionHanded;
    }

    public void setDocumentsDelivered(boolean documentsDelivered) {
        this.documentsDelivered = documentsDelivered;
    }

    public void setClearanceStatus(String clearanceStatus) {
        this.clearanceStatus = clearanceStatus;
    }

    /** True only when payment, possession and original documents are all completed. */
    public boolean allHandoverStepsDone() {
        return paymentCleared && possessionHanded && documentsDelivered;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", HandoverClearance.class.getSimpleName() + "[", "]")
                .add("clearanceId='" + getClearanceId() + "'")
                .add("saleId='" + getSaleId() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("buyerName='" + getBuyerName() + "'")
                .add("handoverDate=" + getHandoverDate())
                .add("paymentCleared=" + isPaymentCleared())
                .add("possessionHanded=" + isPossessionHanded())
                .add("documentsDelivered=" + isDocumentsDelivered())
                .add("clearanceStatus='" + getClearanceStatus() + "'")
                .toString();
    }
}
