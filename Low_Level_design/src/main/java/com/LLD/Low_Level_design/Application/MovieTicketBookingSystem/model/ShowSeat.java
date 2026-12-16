package com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.model;

import com.LLD.Low_Level_design.Application.MovieTicketBookingSystem.Enum.SeatStatus;

import java.math.BigDecimal;
import java.time.Instant;

public class ShowSeat {
    private final String id;
    private final Show show;
    private final Seat seat;
    private final BigDecimal price;

    private SeatStatus seatStatus;
    private String lockedByBookingId;
    private Instant lockedExpiryTime;

    public ShowSeat(String id, Show show, Seat seat, BigDecimal price){
        this.id = id;
        this.show = show;
        this.seat = seat;
        this.price = price;
        this.seatStatus = SeatStatus.AVAILABLE;
    }

    public String getId(){
        return id;
    }

    public Show getShow(){
        return show;
    }

    public Seat getSeat(){
        return seat;
    }

    public BigDecimal getPrice(){
        return price;
    }

    public SeatStatus getSeatStatus(){
        return seatStatus;
    }

    public String getLockedByBookingId(){
        return lockedByBookingId;
    }

    public Instant getLockedExpiryTime(){
        return lockedExpiryTime;
    }

    public boolean isAvailable(Instant now){
        return seatStatus == SeatStatus.AVAILABLE || (seatStatus == SeatStatus.LOCKED && !lockedExpiryTime.isAfter(now));
    }

    public void lock(String bookingId, Instant expiryTime, Instant now){
        if(!isAvailable(now)){
            throw new IllegalStateException("Seat is not available for locking");
        }

        if(!expiryTime.isAfter(now)){
            throw new IllegalArgumentException("Invalid expiry time. It should be after the current time.");
        }

        this.seatStatus = SeatStatus.LOCKED;
        this.lockedByBookingId = bookingId;
        this.lockedExpiryTime = expiryTime;
    }

    public void release(String bookingId){
        if(seatStatus == SeatStatus.LOCKED && bookingId.equals(lockedByBookingId)){
            this.seatStatus = SeatStatus.AVAILABLE;
            this.lockedByBookingId = null;
            this.lockedExpiryTime = null;
        }
    }

    public void confirm(String bookingId, Instant now){
        if(seatStatus != SeatStatus.LOCKED || !bookingId.equals(lockedByBookingId) || lockedExpiryTime.isBefore(now)){
            throw new IllegalStateException("Seat cannot be confirmed. It is either not locked, locked by another booking, or the lock has expired.");
        }

        this.seatStatus = SeatStatus.BOOKED;
        this.lockedByBookingId = null;
        this.lockedExpiryTime = null;
    }
}
