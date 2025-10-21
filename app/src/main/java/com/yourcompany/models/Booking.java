package com.yourcompany.luxevistaresort.models;

public class Booking {
    public String bookingId;
    public String userEmail;
    public String itemName;
    public String travelDate;
    public String status;
    public int days;
    public double totalPrice;
    public String type;    // For BookingHistoryAdapter
    public String extra;   // Optional extra info
    public int quantity;   // Optional quantity

    public Booking() { }

    public Booking(String bookingId, String userEmail, String itemName, String travelDate,
                   String status, int days, double totalPrice, String type, String extra, int quantity) {
        this.bookingId = bookingId;
        this.userEmail = userEmail;
        this.itemName = itemName;
        this.travelDate = travelDate;
        this.status = status;
        this.days = days;
        this.totalPrice = totalPrice;
        this.type = type;
        this.extra = extra;
        this.quantity = quantity;
    }
}
