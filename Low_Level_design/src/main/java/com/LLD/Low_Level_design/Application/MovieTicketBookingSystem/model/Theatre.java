package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
    private final String id;
    private final String name;
    private final City city;
    private final List<Screen> screens;

    public Theatre(String id, String name, City city){
        this. id = id;
        this.name = name;
        this.city = city;
        screens = new ArrayList<>();
    }

    public void addScreen(Screen screen){
        screens.add(screen);;
    }
}
