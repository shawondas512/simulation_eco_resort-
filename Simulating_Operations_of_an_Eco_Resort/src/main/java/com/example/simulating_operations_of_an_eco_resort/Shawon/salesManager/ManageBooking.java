package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import com.example.simulating_operations_of_an_eco_resort.User;

import java.io.Serializable;
import java.time.LocalDate;

public class ManageBooking extends User implements Serializable {
    private String name;
    private int number;
    private LocalDate date;
    private int numberOfGuest;
    private String payment;

    public ManageBooking(String email, String name, int number, LocalDate date, int numberOfGuest, String payment) {
        super(email);
        this.name = name;
        this.number = number;
        this.date = date;
        this.numberOfGuest = numberOfGuest;
        this.payment = payment;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getNumberOfGuest() {
        return numberOfGuest;
    }

    public void setNumberOfGuest(int numberOfGuest) {
        this.numberOfGuest = numberOfGuest;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }


}
