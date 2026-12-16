package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

public class Movie {
    private String id;
    private String title;
    private String language;
    private int durationInMinutes;

    public Movie(String id, String title, String language, int durationInMinutes){
        this.id = id;
        this.title = title;
        this.language = language;
        this.durationInMinutes = durationInMinutes;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        this.durationInMinutes = durationInMinutes;
    }
}
