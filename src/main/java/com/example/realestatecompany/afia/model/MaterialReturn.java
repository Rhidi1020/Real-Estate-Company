
package com.example.realestatecompany.afia.model;

import java.io.Serializable;
import java.time.LocalDate;

public class MaterialReturn implements Serializable {

    private String returnId;
    private String deliveryId;
    private String materialId;
    private double quantity;
    private LocalDate returnDate;
    private String reason;

    public MaterialReturn(String returnId, String deliveryId, String materialId,
                          double quantity, LocalDate returnDate, String reason) {
        this.returnId = returnId;
        this.deliveryId = deliveryId;
        this.materialId = materialId;
        this.quantity = quantity;
        this.returnDate = returnDate;
        this.reason = reason;
    }

    public String getReturnId() {
        return returnId;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public String getMaterialId() {
        return materialId;
    }

    public double getQuantity() {
        return quantity;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public String getReason() {
        return reason;
    }
}
