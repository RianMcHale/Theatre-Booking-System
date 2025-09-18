package com.example.theatrebookingsystem2.models;

public class Show {
    private String showName;
    private String runningTime;
    private String startDate;
    private String endDate;
    private double stallPrice;
    private double balconyPrice;
    private double circlePrice;
    private int stallSeats;
    private int balconySeats;
    private int circleSeats;
    public Show(String showName, String runningTime, String startDate, String endDate, double stallPrice, double balconyPrice, double circlePrice) {
        this.showName = showName;
        this.runningTime = runningTime;
        this.startDate = startDate;
        this.endDate = endDate;
        this.stallPrice = stallPrice;
        this.balconyPrice = balconyPrice;
        this.circlePrice = circlePrice;
    }

    public String getShowName() {
        return showName;
    }

    public void setShowName(String showName) {
        this.showName = showName;
    }

    public String getRunningTime() {
        return runningTime;
    }

    public void setRunningTime(String runningTime) {
        this.runningTime = runningTime;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public double getStallPrice() {
        return stallPrice;
    }

    public void setStallPrice(double stallPrice) {
        this.stallPrice = stallPrice;
    }

    public double getBalconyPrice() {
        return balconyPrice;
    }

    public void setBalconyPrice(double balconyPrice) {
        this.balconyPrice = balconyPrice;
    }

    public double getCirclePrice() {
        return circlePrice;
    }

    public void setCirclePrice(double circlePrice) {
        this.circlePrice = circlePrice;
    }

    public String toString(){
        return
                "Show Name: "+ showName+ ", Start Time: " + runningTime + ", Start Date: " + startDate + ", End Date: " + endDate + ", Stall Price: " + stallPrice + ", Balcony Price: " + balconyPrice + ", Circle Price: " + circlePrice;
    }
}
