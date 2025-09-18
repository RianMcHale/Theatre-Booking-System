package com.example.theatrebookingsystem2.controller;

import com.example.theatrebookingsystem2.models.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class TheatreController {

    @FXML private TextField showName, runTime, stallPrice, balconyPrice, circlePrice;
    @FXML private DatePicker startDate, endDate;
    @FXML private ListView<Show> showListView;
    @FXML private Button addShow, deleteShow, resetShow;
    @FXML private Label showCounter;

    @FXML private TextField customerName, emailAddress, phoneNumber, customerId;
    @FXML private ListView<Customer> customerListView;
    @FXML private Button addCustomer, deleteCustomer, resetCustomer;
    @FXML private Label customerCount;

    @FXML private ListView<Performance> performanceListView;
    @FXML private ChoiceBox<Show> showChoiceBox;
    @FXML private ChoiceBox<String> timeChoiceBox;
    @FXML private Button addPerformance, deletePerformance, resetPerformance;
    @FXML private Label performanceCounter;

    @FXML private ListView<Booking> bookingListView;
    @FXML private ChoiceBox<Customer> customerChoiceBox;
    @FXML private ChoiceBox<Customer> seatCustomerCB;
    @FXML private ChoiceBox<Performance> performanceChoiceBox;
    @FXML private ChoiceBox<String> stallCB, balconyCB, circleCB;
    @FXML private Button addBooking, deleteBooking, resetBooking;
    @FXML private Label bookingCounter;

    @FXML private Button load, save, reset;
    @FXML private Button seatButton;

    public LinkedList<Show> showList;
    public LinkedList<Customer> customerList;
    public LinkedList<Performance> performanceList;
    public LinkedList<Booking> bookingList;

    @FXML
    public void initialize() {
        showList = new LinkedList<>();
        performanceList = new LinkedList<>();
        customerList = new LinkedList<>();
        bookingList = new LinkedList<>();

        updateShowChoiceBox();
        updateSeatChoiceBoxes();
        updateCustomerChoiceBox();
        updatePerformanceChoiceBox();
        updateSeatCustomerChoiceBox();

        updateCounters();
    }

    private void updateShowChoiceBox() {
        showChoiceBox.getItems().clear();
        for (int i = 0; i < showList.getSize(); i++) {
            showChoiceBox.getItems().add(showList.get(i));
        }
    }

    private void updateCustomerChoiceBox() {
        customerChoiceBox.getItems().clear();
        for (int i = 0; i < customerList.getSize(); i++) {
            customerChoiceBox.getItems().add(customerList.get(i));
        }
    }

    private void updatePerformanceChoiceBox() {
        performanceChoiceBox.getItems().clear();
        for (int i = 0; i < performanceList.getSize(); i++) {
            performanceChoiceBox.getItems().add(performanceList.get(i));
        }
    }
    private void updateSeatCustomerChoiceBox() {
        seatCustomerCB.getItems().clear();
        for (int i = 0; i < customerList.getSize(); i++) {
            seatCustomerCB.getItems().add(customerList.get(i));
        }
    }

    private void updateSeatChoiceBoxes() {
        String[] stallSeats = {
                "S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11", "S12", "S13", "S14", "S15", "S16", "S17", "S18", "S19", "S20", "S21", "S22", "S23", "S24", "S25", "S26", "S27", "S28", "S29", "S30", "S31", "S32", "S33", "S34", "S35", "S36", "S37", "S38", "S39", "S40"
        };
        String[] balconySeats = {
                "B1", "B2", "B3", "B4", "B5", "B6", "B7", "B8", "B9", "B10", "B11", "B12", "B13", "B14", "B15", "B16", "B17", "B18", "B19", "B20", "B21", "B22", "B23", "B24"
        };
        String[] circleSeats = {
                "C1", "C2", "C3", "C4", "C5", "C6", "C7", "C8", "C9", "C10", "C11", "C12", "C13", "C14", "C15", "C16", "C17", "C18", "C19", "C20", "C21", "C22", "C23", "C24", "C25", "C26", "C27", "C28", "C29", "C30"
        };

        stallCB.getItems().clear();
        balconyCB.getItems().clear();
        circleCB.getItems().clear();

        for (String seat : stallSeats) {
            stallCB.getItems().add(seat);
        }
        for (String seat : balconySeats) {
            balconyCB.getItems().add(seat);
        }
        for (String seat : circleSeats) {
            circleCB.getItems().add(seat);
        }
    }

    @FXML
    private void addShow() {
        Show newShow = new Show(
                showName.getText(),
                runTime.getText(),
                startDate.getValue().toString(),
                endDate.getValue().toString(),
                // parse stall price as double, will throw exception if invalid
                Double.parseDouble(stallPrice.getText()),

                // parse balcony price as double, will throw exception if invalid
                Double.parseDouble(balconyPrice.getText()),

                // parse circle price as double, will throw exception if invalid
                Double.parseDouble(circlePrice.getText())
        );
        showList.add(newShow);
        showListView.getItems().add(newShow);
        updateCounters();
        updateShowChoiceBox();
    }

    @FXML
    public void deleteShow() {
        Show selectedShow = showListView.getSelectionModel().getSelectedItem();
        if (selectedShow != null) {
            showList.remove(selectedShow);
            showListView.getItems().remove(selectedShow);
            updateCounters();
            updateShowChoiceBox();
        }
    }

    @FXML
    public void resetShow() {
        showListView.getItems().clear();
        showList = new LinkedList<>();
        updateShowChoiceBox();
    }

    @FXML
    private void addCustomer() {
        Customer newCustomer = new Customer(customerId.getText(), customerName.getText(), emailAddress.getText(), phoneNumber.getText());
        customerList.add(newCustomer);
        customerListView.getItems().add(newCustomer);
        updateCounters();
        updateCustomerChoiceBox();
        updateSeatCustomerChoiceBox();
    }

    @FXML
    public void deleteCustomer() {
        Customer selectedCustomer = customerListView.getSelectionModel().getSelectedItem();
        if (selectedCustomer != null) {
            customerList.remove(selectedCustomer);
            customerListView.getItems().remove(selectedCustomer);
            updateCounters();
            updateCustomerChoiceBox();
        }
    }

    @FXML
    public void resetCustomer() {
        customerListView.getItems().clear();
        customerList = new LinkedList<>();
        updateCustomerChoiceBox();
    }

    @FXML
    private void addPerformance() {
        String performanceId = "Some ID or description";
        Show selectedShow = showChoiceBox.getValue();
        String performanceTime = timeChoiceBox.getValue();
        String performanceDate = "2024-01-01";

        Performance newPerformance = new Performance(performanceId, selectedShow, performanceDate, performanceTime);

        performanceList.add(newPerformance);
        performanceListView.getItems().add(newPerformance);
        updateCounters();
        updatePerformanceChoiceBox();
    }


    @FXML
    public void deletePerformance() {
        Performance selectedPerformance = performanceListView.getSelectionModel().getSelectedItem();
        if (selectedPerformance != null) {
            performanceList.remove(selectedPerformance);
            performanceListView.getItems().remove(selectedPerformance);
            updateCounters();
            updatePerformanceChoiceBox();
        }
    }

    @FXML
    public void resetPerformance() {
        performanceListView.getItems().clear();
        performanceList = new LinkedList<>();
        updatePerformanceChoiceBox();
    }

    @FXML
    private void addBooking() {
        String bookingId = "someBookingId";
        Customer selectedCustomer = customerChoiceBox.getValue();
        Performance selectedPerformance = performanceChoiceBox.getValue();
        String seat = "A1";

        Booking newBooking = new Booking(bookingId, selectedCustomer, selectedPerformance, seat);

        bookingList.add(newBooking);
        bookingListView.getItems().add(newBooking);
        updateCounters();
    }



    @FXML
    private void deleteBooking() {
        Booking selectedBooking = bookingListView.getSelectionModel().getSelectedItem();
        if (selectedBooking != null) {
            bookingList.remove(selectedBooking);
            bookingListView.getItems().remove(selectedBooking);
            updateCounters();
        }
    }

    @FXML
    private void resetBooking() {
        bookingListView.getItems().clear();
        bookingList = new LinkedList<>();
    }

    @FXML
    private void load() {
    }

    @FXML
    private void save() {
    }

    @FXML private void reset() {
        customerList = new LinkedList<>();
        showList = new LinkedList<>();
        performanceList = new LinkedList<>();
        bookingList = new LinkedList<>();
        customerListView.getItems().clear();
        showListView.getItems().clear();
        bookingListView.getItems().clear();
        performanceListView.getItems().clear();
        updateCustomerChoiceBox();
        updatePerformanceChoiceBox();
        updateSeatCustomerChoiceBox();
        updateSeatChoiceBoxes();
    }


    private void updateCounters() {
        System.out.println("Shows: " + showList.getSize());
        System.out.println("Performances: " + performanceList.getSize());
        System.out.println("Customers: " + customerList.getSize());
        System.out.println("Bookings: " + bookingList.getSize());
    }
}
