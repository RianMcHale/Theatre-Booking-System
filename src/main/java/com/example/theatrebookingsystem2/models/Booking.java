package com.example.theatrebookingsystem2.models;

public class Booking {
    private String bookingId;
    private Customer customer;
    private Performance performance;
    private String seat;

    public Booking(String bookingId, Customer customer, Performance performance, String seat) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.performance = performance;
        this.seat = seat;
    }

    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId) {
        this.bookingId = bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Performance getPerformance() {
        return performance;
    }

    public void setPerformance(Performance performance) {
        this.performance = performance;
    }

    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }

    public String toString(){
        return
                "Booking ID: "+ bookingId+ ", Customer: " + customer + ", Performance: " + performance + ", Seat: " + seat;
    }
}
