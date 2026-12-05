package model;

import java.time.LocalDate;

public class Payment {

    // Attributes
    private int paymentId;
    private int bookingId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;
    private LocalDate paymentDate;

    // Constructor
    public Payment(int paymentId, int bookingId,
                   double amount, String paymentMethod) {

        this.paymentId = paymentId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = "Paid";
        this.paymentDate = LocalDate.now();
    }

    // Getters
    public int getPaymentId() {
        return paymentId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    // Display Payment Details
    public void displayPaymentDetails() {

        System.out.println("Payment ID: " + paymentId);
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Payment Status: " + paymentStatus);
        System.out.println("Payment Date: " + paymentDate);
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }
}