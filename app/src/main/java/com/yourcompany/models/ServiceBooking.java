package com.yourcompany.luxevistaresort.models;

public class ServiceBooking {

    public String bookingId;     // Unique key
    public String userEmail;     // Logged-in user email
    public String serviceName;   // Service name
    public int quantity;         // No. of sessions
    public int pricePerSession;  // Price per session
    public int totalPrice;       // quantity * pricePerSession
    public String date;          // Service date
    public String status;        // Confirmed / Cancelled

    public ServiceBooking() {}

    public ServiceBooking(String bookingId, String userEmail, String serviceName, int quantity,
                          int pricePerSession, int totalPrice, String date, String status) {
        this.bookingId = bookingId;
        this.userEmail = userEmail;
        this.serviceName = serviceName;
        this.quantity = quantity;
        this.pricePerSession = pricePerSession;
        this.totalPrice = totalPrice;
        this.date = date;
        this.status = status;
    }
}
