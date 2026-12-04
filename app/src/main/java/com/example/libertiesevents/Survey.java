package com.example.libertiesevents;

import java.util.List;

public class Survey {
    private String title;
    private List<String> questions;

    public Survey() {
    }

    public Survey(String title, List<String> questions) {
        this.title = title;
        this.questions = questions;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getQuestions() {
        return questions;
    }
}
