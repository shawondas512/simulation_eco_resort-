package com.example.simulating_operations_of_an_eco_resort.Shawon.salesManager;

import java.io.Serializable;
import java.time.LocalDate;

public class MarketingLead implements Serializable {
    private String name;
    private int number;
    private  String source;
    private LocalDate date;

    public MarketingLead(String name, int number, String source, LocalDate date) {
        this.name = name;
        this.number = number;
        this.source = source;
        this.date = date;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


}
