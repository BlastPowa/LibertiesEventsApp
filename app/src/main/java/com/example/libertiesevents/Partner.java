package com.example.libertiesevents;

public class Partner {
    private String name;
    private String contactEmail;

    public Partner() {
    }

    public Partner(String name, String contactEmail) {
        this.name = name;
        this.contactEmail = contactEmail;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }
}
