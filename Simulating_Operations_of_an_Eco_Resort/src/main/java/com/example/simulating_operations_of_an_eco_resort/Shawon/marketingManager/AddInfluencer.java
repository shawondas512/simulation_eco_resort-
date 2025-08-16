package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import com.example.simulating_operations_of_an_eco_resort.User;

import java.io.Serializable;

public class AddInfluencer extends User implements Serializable {
    private String name;
    private int mobile;
    private String address;
    private String platform;

    public AddInfluencer(String email, String name, int mobile, String address, String platform) {
        super(email);
        this.name = name;
        this.mobile = mobile;
        this.address = address;
        this.platform = platform;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getMobile() {
        return mobile;
    }

    public void setMobile(int mobile) {
        this.mobile = mobile;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }
}
