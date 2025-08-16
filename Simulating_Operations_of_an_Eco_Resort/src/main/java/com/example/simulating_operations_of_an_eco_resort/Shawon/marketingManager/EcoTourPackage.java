package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import com.example.simulating_operations_of_an_eco_resort.User;

import java.io.Serializable;
import java.time.LocalDate;

public class EcoTourPackage extends User implements Serializable {
    private String packageName;
    private int price;
    private LocalDate duration;
    private String avalibality;

    public EcoTourPackage(String email, String packageName, int price, LocalDate duration, String avalibality) {
        super(email);
        this.packageName = packageName;
        this.price = price;
        this.duration = duration;
        this.avalibality = avalibality;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public LocalDate getDuration() {
        return duration;
    }

    public void setDuration(LocalDate duration) {
        this.duration = duration;
    }

    public String getAvalibality() {
        return avalibality;
    }

    public void setAvalibality(String avalibality) {
        this.avalibality = avalibality;
    }
}
