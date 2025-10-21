package com.yourcompany.luxevistaresort.models;

public class User {
    public String firstName, lastName, email, uid;

    public User() {
        // Required empty constructor for Firebase
    }

    public User(String firstName, String lastName, String email, String uid) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.uid = uid;
    }
}
