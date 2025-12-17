package com.example.library;

public class DVD extends LibraryItem {
    private String director;
    private int duration; // in minutes

    public DVD(String id, String title, String director, int duration) {
        super(id, title);
        this.director = director;
        this.duration = duration;
    }

    @Override
    public String getDetails() {
        return "DVD: " + getTitle() + " directed by " + director + ", Duration: " + duration + " mins";
    }
}