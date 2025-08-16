package com.example.simulating_operations_of_an_eco_resort.Shawon.marketingManager;

import com.example.simulating_operations_of_an_eco_resort.User;

import java.io.Serializable;
import java.time.LocalDate;

public class CreateCamping extends User implements Serializable {
    private String campingType;
    private LocalDate start;
    private String targetAudience;
    private LocalDate end;
    private String platform;
    private String mediAtach;

    public CreateCamping(String email, String campingType, LocalDate start, String targetAudience, LocalDate end, String platform, String mediAtach) {
        super(email);
        this.campingType = campingType;
        this.start = start;
        this.targetAudience = targetAudience;
        this.end = end;
        this.platform = platform;
        this.mediAtach = mediAtach;
    }

    public String getCampingType() {
        return campingType;
    }

    public void setCampingType(String campingType) {
        this.campingType = campingType;
    }

    public LocalDate getStart() {
        return start;
    }

    public void setStart(LocalDate start) {
        this.start = start;
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public LocalDate getEnd() {
        return end;
    }

    public void setEnd(LocalDate end) {
        this.end = end;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getMediAtach() {
        return mediAtach;
    }

    public void setMediAtach(String mediAtach) {
        this.mediAtach = mediAtach;
    }

    @Override
    public String toString() {
        return "CreateCamping{" +
                "campingType='" + campingType + '\'' +
                ", start=" + start +
                ", targetAudience='" + targetAudience + '\'' +
                ", end=" + end +
                ", platform='" + platform + '\'' +
                ", mediAtach='" + mediAtach + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
