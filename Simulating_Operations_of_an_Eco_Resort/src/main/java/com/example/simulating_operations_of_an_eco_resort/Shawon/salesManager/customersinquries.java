package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import java.io.Serializable;
import java.time.LocalDate;

public class customersinquries implements Serializable {
    private String name;
    private int number;
    private LocalDate date;
    private String type;

    public customersinquries(String name, int number, LocalDate date, String type) {
        this.name = name;
        this.number = number;
        this.date = date;
        this.type = type;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
