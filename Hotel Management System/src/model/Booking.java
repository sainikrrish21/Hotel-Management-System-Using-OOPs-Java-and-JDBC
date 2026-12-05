package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {

    // Attributes
    private int bookingId;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;
    private boolean isCancelled;

    // Constructor
    public Booking(int bookingId, Guest guest, Room room,
               LocalDate checkInDate, LocalDate checkOutDate) {

        // Validate Guest and Room
        if (guest == null || room == null) {
            throw new IllegalArgumentException("Guest and Room cannot be null.");
        }

        // Validate Booking Dates
        if (checkInDate == null || checkOutDate == null) {
            throw new IllegalArgumentException("Booking dates cannot be empty.");
        }

        // Check-in cannot be in the past
        if (checkInDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Check-in date cannot be in the past.");
        }

        // Check-out must be after check-in
        if (!checkOutDate.isAfter(checkInDate)) {
            throw new IllegalArgumentException("Check-out date must be after check-in date.");
        }

        this.bookingId = bookingId;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.isCancelled = false;

        calculateTotalAmount();

    }

    // Calculate total booking amount
    private void calculateTotalAmount() {

        long numberOfNights = ChronoUnit.DAYS.between(
            checkInDate, checkOutDate
        );

        this.totalAmount = numberOfNights * room.getPricePerNight();
    }

    // Display booking details
    public void displayBookingDetails() {

        System.out.println("Booking ID: " + bookingId);
        System.out.println("Guest Name: " + guest.getName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Total Nights: " +
            ChronoUnit.DAYS.between(checkInDate, checkOutDate));
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Booking Status: " + (isCancelled ? "Cancelled" : "Active"));
    }

    // Cancel Booking
    public void cancelBooking() {

        if (isCancelled) {
            System.out.println("This booking is already cancelled.");
            return;
        }

        isCancelled = true;

        System.out.println("Booking cancelled successfully!");
    }

    // Check Booking Status
    public boolean isCancelled() {
        return isCancelled;
    }

    // Get Booking ID
    public int getBookingId() {
        return bookingId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    // Get Room Number
    public int getRoomNumber() {
        return room.getRoomNumber();
    }

    // Get Check-in Date
    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    // Get Check-out Date
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public int getGuestId() {
        return guest.getGuestId();
    }
}
