package com.example.theatrebookingsystem2.models;

public class Performance {
    private String performanceId;
    private Show show;
    private String date;
    private String time;

    public Performance(String performanceId, Show show, String date, String time) {
        this.performanceId = performanceId;
        this.show = show;
        this.date = date;
        this.time = time;
    }

    public String getPerformanceId() {
        return performanceId;
    }

    public void setPerformanceId(String performanceId) {
        this.performanceId = performanceId;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String toString(){
        return
                "Peformance ID: "+ performanceId+ ", Show: " + show + ", Time: " + time + ", Date: " + date;
    }
}
