package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yourcompany.luxevistaresort.adapters.BookingAdapter;
import com.yourcompany.luxevistaresort.models.Booking;


import java.util.ArrayList;
import java.util.List;

public class ManageProfileActivity extends AppCompatActivity {

    private TextView txtUserNameEmail, txtNoBookings;
    private RecyclerView recyclerBookings;
    private BookingAdapter bookingAdapter;
    private List<Booking> bookingList;
    private DatabaseReference bookingRef;
    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_profile);

        txtUserNameEmail = findViewById(R.id.txtUserNameEmail);
        txtNoBookings = findViewById(R.id.txtNoBookings);
        recyclerBookings = findViewById(R.id.recyclerBookings);

        recyclerBookings.setLayoutManager(new LinearLayoutManager(this));
        bookingList = new ArrayList<>();
        bookingAdapter = new BookingAdapter(this, bookingList);
        recyclerBookings.setAdapter(bookingAdapter);

        currentUserEmail = FirebaseAuth.getInstance().getCurrentUser().getEmail();
        txtUserNameEmail.setText(FirebaseAuth.getInstance().getCurrentUser().getDisplayName()
                + " (" + currentUserEmail + ")");

        bookingRef = FirebaseDatabase.getInstance().getReference("bookings");
        loadBookings();
    }

    private void loadBookings() {
        bookingRef.orderByChild("userEmail").equalTo(currentUserEmail)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        bookingList.clear();
                        for (DataSnapshot data : snapshot.getChildren()) {
                            Booking booking = data.getValue(Booking.class);
                            if (booking != null) bookingList.add(booking);
                        }
                        bookingAdapter.notifyDataSetChanged();

                        if (bookingList.isEmpty()) {
                            txtNoBookings.setText("You have no bookings yet.");
                            txtNoBookings.setVisibility(android.view.View.VISIBLE);
                        } else {
                            txtNoBookings.setVisibility(android.view.View.GONE);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(ManageProfileActivity.this, "Failed to load bookings.", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
