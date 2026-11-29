package com.example.realestatecompany.salesExecutive;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.StringJoiner;

public class SaleRecord implements Serializable {
    private String saleId;
    private String propertyId;
    private String buyerName;
    private String buyerPhone;
    private double finalSalePrice;
    private double commissionAmount;
    private LocalDate saleDate;
    private String paymentMethod;

    public SaleRecord(String buyerName, String buyerPhone, double commissionAmount, double finalSalePrice, String paymentMethod, String propertyId, LocalDate saleDate, String saleId) {
        this.buyerName = buyerName;
        this.buyerPhone = buyerPhone;
        this.commissionAmount = commissionAmount;
        this.finalSalePrice = finalSalePrice;
        this.paymentMethod = paymentMethod;
        this.propertyId = propertyId;
        this.saleDate = saleDate;
        this.saleId = saleId;
    }

    public String getBuyerName() {
        return buyerName;
    }

    public String getBuyerPhone() {
        return buyerPhone;
    }

    public double getCommissionAmount() {
        return commissionAmount;
    }

    public double getFinalSalePrice() {
        return finalSalePrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public String getSaleId() {
        return saleId;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public void setBuyerPhone(String buyerPhone) {
        this.buyerPhone = buyerPhone;
    }

    public void setCommissionAmount(double commissionAmount) {
        this.commissionAmount = commissionAmount;
    }

    public void setFinalSalePrice(double finalSalePrice) {
        this.finalSalePrice = finalSalePrice;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public void setSaleId(String saleId) {
        this.saleId = saleId;
    }

    @Override
    public String toString() {
        return new StringJoiner(", ", SaleRecord.class.getSimpleName() + "[", "]")
                .add("buyerName='" + getBuyerName() + "'")
                .add("buyerPhone='" + getBuyerPhone() + "'")
                .add("commissionAmount=" + getCommissionAmount())
                .add("finalSalePrice=" + getFinalSalePrice())
                .add("paymentMethod='" + getPaymentMethod() + "'")
                .add("propertyId='" + getPropertyId() + "'")
                .add("saleDate=" + getSaleDate())
                .add("saleId='" + getSaleId() + "'")
                .toString();
    }
}
