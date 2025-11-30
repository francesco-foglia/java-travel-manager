package model;

public class Trip {
    private String id;
    private String date;
    private String duration;
    private String departure;
    private String arrival;
    private String available;

    public Trip(String id, String date, String duration, String departure, String arrival, String available) {
        this.id = id;
        this.date = date;
        this.duration = duration;
        this.departure = departure;
        this.arrival = arrival;
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public String getDuration() {
        return duration;
    }

    public String getDeparture() {
        return departure;
    }

    public String getArrival() {
        return arrival;
    }

    public String getAvailable() {
        return available;
    }

    public void setAvailable(String available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return id + " - " + date + " - " + duration + " - " + departure + " - " + arrival + " - " + available;
    }

    public String toCSV() {
        return id + ";" + date + ";" + duration + ";" + departure + ";" + arrival + ";" + available;
    }
}
