package com.example.realestatecompany.atika.nonuser;

public class MeetingRoom {

    private final String roomId;

    private String roomName;
    private String roomNumber;
    private int capacity;
    private String location;
    private String status;

    public MeetingRoom(String roomId, String roomName, String roomNumber, int capacity, String location, String status) {

        this.roomId = roomId;
        this.roomName = roomName;
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        this.location = location;
        this.status = status;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MeetingRoom{" +
                "roomId='" + roomId + '\'' +
                ", roomName='" + roomName + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                ", capacity=" + capacity +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}