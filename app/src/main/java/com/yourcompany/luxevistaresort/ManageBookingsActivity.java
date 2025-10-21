package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import com.yourcompany.luxevistaresort.adapters.BookingAdapter;
import com.yourcompany.luxevistaresort.models.Booking;

import java.util.ArrayList;
import java.util.List;

public class ManageBookingsActivity extends AppCompatActivity {

    private RecyclerView recyclerBookings;
    private TextView tvNoBookings;
    private BookingAdapter adapter;
    private List<Booking> bookingList; // ✅ Declare the booking list

    private DatabaseReference bookingsRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_bookings); // ✅ Make sure this XML exists

        // Initialize views
        recyclerBookings = findViewById(R.id.recyclerBookings);
        tvNoBookings = findViewById(R.id.tvNoBookings);
        recyclerBookings.setLayoutManager(new LinearLayoutManager(this));

        // Initialize booking list and adapter
        bookingList = new ArrayList<>();
        adapter = new BookingAdapter(this, bookingList);
        recyclerBookings.setAdapter(adapter);

        // Firebase reference
        bookingsRef = FirebaseDatabase.getInstance().getReference("bookings");

        // Load current user's bookings
        String userEmail = FirebaseAuth.getInstance().getCurrentUser().getEmail().replace(".", "_");
        loadUserBookings(userEmail);
    }

    private void loadUserBookings(String userEmail) {
        bookingsRef.orderByChild("userEmail").equalTo(userEmail)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        bookingList.clear();
                        for (DataSnapshot data : snapshot.getChildren()) {
                            Booking booking = data.getValue(Booking.class);
                            if (booking != null) {
                                bookingList.add(booking);
                            }
                        }

                        adapter.notifyDataSetChanged();
                        tvNoBookings.setVisibility(bookingList.isEmpty() ? View.VISIBLE : View.GONE);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        // Optional: handle error
                    }
                });
    }
}
