package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

import com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.Enum.SeatType;

public class Seat {
    private String id;
    private String row;
    private int seatNumber;
    private SeatType seatType;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRow() {
        return row;
    }

    public void setRow(String row) {
        this.row = row;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public SeatType getSeatType() {
        return seatType;
    }

    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }

    public String getSeatLabel(){
        return row + seatNumber;
    }

    public Seat(String id, String row, int seatNumber, SeatType seatType){
        this.id = id;
        this.row = row;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }
}
