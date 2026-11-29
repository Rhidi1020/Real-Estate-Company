package com.example.realestatecompany.Atika.nonuser;

public class MeetingRoomBooking {

    private final String bookingId;

    private String roomId;
    private String receptionistId;
    private String bookingDate;
    private String startTime;
    private String endTime;
    private String bookedFor;
    private String purpose;
    private int attendees;
    private String status;

    public MeetingRoomBooking(String bookingId, String roomId, String receptionistId, String bookingDate, String startTime, String endTime, String bookedFor, String purpose, int attendees, String status) {

        this.bookingId = bookingId;
        this.roomId = roomId;
        this.receptionistId = receptionistId;
        this.bookingDate = bookingDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.bookedFor = bookedFor;
        this.purpose = purpose;
        this.attendees = attendees;
        this.status = status;
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getReceptionistId() {
        return receptionistId;
    }

    public void setReceptionistId(String receptionistId) {
        this.receptionistId = receptionistId;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getBookedFor() {
        return bookedFor;
    }

    public void setBookedFor(String bookedFor) {
        this.bookedFor = bookedFor;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public int getAttendees() {
        return attendees;
    }

    public void setAttendees(int attendees) {
        this.attendees = attendees;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "MeetingRoomBooking{" +
                "bookingId='" + bookingId + '\'' +
                ", roomId='" + roomId + '\'' +
                ", receptionistId='" + receptionistId + '\'' +
                ", bookingDate='" + bookingDate + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", bookedFor='" + bookedFor + '\'' +
                ", purpose='" + purpose + '\'' +
                ", attendees=" + attendees +
                ", status='" + status + '\'' +
                '}';
    }
}
