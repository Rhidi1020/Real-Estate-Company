
package com.example.realestatecompany.afia.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Delivery implements Serializable {

    private String deliveryId;
    private String quotationId;
    private double quantity;
    private LocalDate deliveryDate;
    private String status;

    public Delivery(String deliveryId, String quotationId, double quantity) {
        this.deliveryId = deliveryId;
        this.quotationId = quotationId;
        this.quantity = quantity;
        this.status = "Pending";
    }

    public void recordDelivery(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        this.status = "Delivered";
    }

    public void reportDelay() {
        this.status = "Delayed";
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public String getQuotationId() {
        return quotationId;
    }

    public double getQuantity() {
        return quantity;
    }

    public LocalDate getDeliveryDate() {
        return deliveryDate;
    }

    public String getStatus() {
        return status;
    }
}
