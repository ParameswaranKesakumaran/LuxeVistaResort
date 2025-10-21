package com.yourcompany.luxevistaresort.models;

public class Room {
    private String id;
    private String roomName;
    private String roomPrice;
    private String roomImage;

    // Required empty constructor for Firebase
    public Room() {}

    public Room(String id, String roomName, String roomPrice, String roomImage) {
        this.id = id;
        this.roomName = roomName;
        this.roomPrice = roomPrice;
        this.roomImage = roomImage;
    }

    // Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRoomName() {
        return roomName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public String getRoomPrice() {
        return roomPrice;
    }

    public void setRoomPrice(String roomPrice) {
        this.roomPrice = roomPrice;
    }

    public String getRoomImage() {
        return roomImage;
    }

    public void setRoomImage(String roomImage) {
        this.roomImage = roomImage;
    }
}
