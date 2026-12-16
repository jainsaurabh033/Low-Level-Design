package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

import java.time.LocalDateTime;

public class Show {
    private String id;
    private Movie movie;
    private Screen screen;
    private LocalDateTime starttime;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public LocalDateTime getStarttime() {
        return starttime;
    }

    public void setStarttime(LocalDateTime starttime) {
        this.starttime = starttime;
    }

    public LocalDateTime getEndTime(){
        return starttime.plusMinutes(movie.getDurationInMinutes());
    }

    public Show(String id, Movie movie, Screen screen, LocalDateTime starttime){
        this.id = id;
        this.movie = movie;
        this.screen = screen;
        this.starttime = starttime;
   }


}
