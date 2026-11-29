
package com.example.realestatecompany.afia.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Invoice implements Serializable {

    private String invoiceId;
    private String deliveryId;
    private double amount;
    private LocalDate invoiceDate;

    public Invoice(String invoiceId, String deliveryId,
                   double amount, LocalDate invoiceDate) {
        this.invoiceId = invoiceId;
        this.deliveryId = deliveryId;
        this.amount = amount;
        this.invoiceDate = invoiceDate;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDate getInvoiceDate() {
        return invoiceDate;
    }
}
