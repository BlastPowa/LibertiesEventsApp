package com.example.libertiesevents;

import java.util.List;

public class Event {
    private String title;
    private String description;
    private String category;
    private String organiser;
    private String start;
    private String end;
    private String recurrence;
    private String venueName;
    private String address;
    private String eircode;
    private String area;
    private double lat;
    private double lng;
    private int capacity;
    private boolean free;
    private List<String> accessibility;

    public Event() {
    }

    public Event(String title, String description, String category, String organiser, String start, String end,
                 String recurrence, String venueName, String address, String eircode, String area, double lat,
                 double lng, int capacity, boolean free, List<String> accessibility) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.organiser = organiser;
        this.start = start;
        this.end = end;
        this.recurrence = recurrence;
        this.venueName = venueName;
        this.address = address;
        this.eircode = eircode;
        this.area = area;
        this.lat = lat;
        this.lng = lng;
        this.capacity = capacity;
        this.free = free;
        this.accessibility = accessibility;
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

    public String getRecurrence() {
        return recurrence;
    }

    public String getVenueName() {
        return venueName;
    }

    public String getAddress() {
        return address;
    }

    public String getEircode() {
        return eircode;
    }

    public String getArea() {
        return area;
    }

    public double getLat() {
        return lat;
    }

    public double getLng() {
        return lng;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isFree() {
        return free;
    }

    public List<String> getAccessibility() {
        return accessibility;
    }
}
