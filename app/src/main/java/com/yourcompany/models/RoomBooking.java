package com.yourcompany.luxevistaresort.models;

public class RoomBooking {

    public String bookingId;     // Unique key
    public String userEmail;     // Logged-in user email
    public String roomName;      // Room name
    public String checkInDate;   // Check-in
    public String checkOutDate;  // Check-out
    public int nights;           // Number of nights
    public int pricePerNight;    // Room price per night
    public int totalPrice;       // nights * pricePerNight
    public String status;        // Confirmed / Cancelled

    public RoomBooking() {}

    public RoomBooking(String bookingId, String userEmail, String roomName, String checkInDate,
                       String checkOutDate, int nights, int pricePerNight, int totalPrice, String status) {
        this.bookingId = bookingId;
        this.userEmail = userEmail;
        this.roomName = roomName;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.nights = nights;
        this.pricePerNight = pricePerNight;
        this.totalPrice = totalPrice;
        this.status = status;
    }
}
