package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import com.example.simulating_operations_of_an_eco_resort.User;

import java.io.Serializable;
import java.time.LocalDate;

public class SeasonalPromotion extends User implements Serializable {
    private String name;
    private String type;
    private String target;
    private LocalDate start;
    private LocalDate end;

    public SeasonalPromotion(String email, String name, String type, String target, LocalDate start, LocalDate end) {
        super(email);
        this.name = name;
        this.type = type;
        this.target = target;
        this.start = start;
        this.end = end;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTarget() {
        return target;
    }

    public void setTarget(String target) {
        this.target = target;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }
}
