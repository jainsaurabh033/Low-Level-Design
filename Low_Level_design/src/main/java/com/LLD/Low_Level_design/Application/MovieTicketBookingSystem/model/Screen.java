package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    private String id;
    private String name;
    private List<Seat> seats;

    public Screen(String id, String name){
        this.id = id;
        this.name = name;
        seats = new ArrayList<>();
    }

    public void addSeat(Seat seat){
        seats.add(seat);
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public List<Seat> getSeats(){
        return List.copyOf(seats);
    }
}
