package model;

public class Booking {
    private String id;
    private String tripId;
    private String userId;

    public Booking(String id, String tripId, String userId) {
        this.id = id;
        this.tripId = tripId;
        this.userId = userId;
    }

    public String getId() {
        return id;
    }

    public String getTripId() {
        return tripId;
    }

    public String getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return "Booking ID: " + id + ", Trip ID: " + tripId + ", User ID: " + userId;
    }

    public String toCSV() {
        return id + ";" + tripId + ";" + userId;
    }
}
