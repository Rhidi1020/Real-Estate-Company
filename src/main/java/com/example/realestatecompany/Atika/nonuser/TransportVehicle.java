package com.example.realestatecompany.Atika.nonuser;

public class TransportVehicle {

    private final String vehicleId;

    private String vehicleNumber;
    private String vehicleType;
    private int seatCapacity;
    private String driverName;
    private String driverPhone;
    private String status;

    public TransportVehicle(String vehicleId,
                            String vehicleNumber,
                            String vehicleType,
                            int seatCapacity,
                            String driverName,
                            String driverPhone,
                            String status) {

        this.vehicleId = vehicleId;
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.seatCapacity = seatCapacity;
        this.driverName = driverName;
        this.driverPhone = driverPhone;
        this.status = status;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getDriverPhone() {
        return driverPhone;
    }

    public void setDriverPhone(String driverPhone) {
        this.driverPhone = driverPhone;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "TransportVehicle{" +
                "vehicleId='" + vehicleId + '\'' +
                ", vehicleNumber='" + vehicleNumber + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", seatCapacity=" + seatCapacity +
                ", driverName='" + driverName + '\'' +
                ", driverPhone='" + driverPhone + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}