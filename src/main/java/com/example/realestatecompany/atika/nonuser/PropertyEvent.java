package com.example.realestatecompany.atika.nonuser;

public class PropertyEvent {

    private final String eventId;

    private String eventName;
    private String eventType;
    private String propertyId;
    private String eventDate;
    private String startTime;
    private String endTime;
    private String venue;
    private int maxAttendees;
    private String description;
    private String status;

    public PropertyEvent(String eventId,
                         String eventName,
                         String eventType,
                         String propertyId,
                         String eventDate,
                         String startTime,
                         String endTime,
                         String venue,
                         int maxAttendees,
                         String description,
                         String status) {

        this.eventId = eventId;
        this.eventName = eventName;
        this.eventType = eventType;
        this.propertyId = propertyId;
        this.eventDate = eventDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.venue = venue;
        this.maxAttendees = maxAttendees;
        this.description = description;
        this.status = status;
    }

    public String getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(String propertyId) {
        this.propertyId = propertyId;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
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

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public int getMaxAttendees() {
        return maxAttendees;
    }

    public void setMaxAttendees(int maxAttendees) {
        this.maxAttendees = maxAttendees;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "PropertyEvent{" +
                "eventId='" + eventId + '\'' +
                ", eventName='" + eventName + '\'' +
                ", eventType='" + eventType + '\'' +
                ", propertyId='" + propertyId + '\'' +
                ", eventDate='" + eventDate + '\'' +
                ", startTime='" + startTime + '\'' +
                ", endTime='" + endTime + '\'' +
                ", venue='" + venue + '\'' +
                ", maxAttendees=" + maxAttendees +
                ", description='" + description + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
