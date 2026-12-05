package com.example.libertiesevents;

public class Event {
    private String title;
    private String description;
    private String category;
    private String organiser;
    private String start;
    private String end;
    private String venueName;
    private double lat;
    private double lng;

    public Event() {
    }

    public Event(String title, String description, String category, String organiser, String start, String end,
                 String venueName, double lat, double lng) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.organiser = organiser;
        this.start = start;
        this.end = end;
        this.venueName = venueName;
        this.lat = lat;
        this.lng = lng;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getOrganiser() {
        return organiser;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }

    public String getVenueName() {
        return venueName;
    }

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }
}
