package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import java.io.Serializable;
import java.time.LocalDate;

public class BokingPlatfrom implements Serializable {
    private String bookingType;
    private int duration;
    private String pastBehaviour;
    private LocalDate date;

    public BokingPlatfrom(String bookingType, int duration, String pastBehaviour, LocalDate date) {
        this.bookingType = bookingType;
        this.duration = duration;
        this.pastBehaviour = pastBehaviour;
        this.date = date;
    }

    public String getBookingType() {
        return bookingType;
    }

    public void setBookingType(String bookingType) {
        this.bookingType = bookingType;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getPastBehaviour() {
        return pastBehaviour;
    }

    public void setPastBehaviour(String pastBehaviour) {
        this.pastBehaviour = pastBehaviour;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
