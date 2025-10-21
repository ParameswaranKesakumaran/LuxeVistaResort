package com.yourcompany.luxevistaresort;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yourcompany.luxevistaresort.adapters.AttractionAdapter;
import com.yourcompany.luxevistaresort.adapters.BookingHistoryAdapter;
import com.yourcompany.luxevistaresort.models.Attraction;
import com.yourcompany.luxevistaresort.models.Booking;

import java.util.ArrayList;
import java.util.List;


public class DashboardActivity extends AppCompatActivity {

    private Button btnRooms, btnServices, btnProfile, btnLogout, btnManageProfile;
    private Button btnBrowseRooms, btnBrowseServices; // ✅ Added
    private RecyclerView recyclerDashboardAttractions, recyclerBookingHistory;
    private TextView txtTravelDates;

    private AttractionAdapter attractionAdapter;
    private BookingHistoryAdapter bookingHistoryAdapter;
    private List<Attraction> attractionList;
    private List<Booking> bookingList;

    private DatabaseReference dbAttractions, dbUser;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize Firebase user
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        dbUser = FirebaseDatabase.getInstance().getReference("users").child(userId);

        // Initialize Buttons
        btnRooms = findViewById(R.id.btnRooms);
        btnServices = findViewById(R.id.btnServices);
        btnProfile = findViewById(R.id.btnProfile);
        btnLogout = findViewById(R.id.btnLogout);
        btnManageProfile = findViewById(R.id.btnManageProfile);

        // Initialize Browse Buttons
        btnBrowseRooms = findViewById(R.id.btnBrowseRooms);
        btnBrowseServices = findViewById(R.id.btnBrowseServices);

        // Initialize TextViews
        txtTravelDates = findViewById(R.id.txtTravelDates);

        // RecyclerView for attractions
        recyclerDashboardAttractions = findViewById(R.id.recyclerDashboardAttractions);
        recyclerDashboardAttractions.setLayoutManager(new GridLayoutManager(this, 2));

        // RecyclerView for Booking History
        recyclerBookingHistory = findViewById(R.id.recyclerBookingHistory);
        recyclerBookingHistory.setLayoutManager(new LinearLayoutManager(this));

        // Setup adapters
        attractionList = new ArrayList<>();
        bookingList = new ArrayList<>();

        attractionAdapter = new AttractionAdapter(this, attractionList);
        recyclerDashboardAttractions.setAdapter(attractionAdapter);

        bookingHistoryAdapter = new BookingHistoryAdapter(this, bookingList);
        recyclerBookingHistory.setAdapter(bookingHistoryAdapter);

        // Firebase References
        dbAttractions = FirebaseDatabase.getInstance().getReference("attractions");

        // Load data
        loadAttractions();
        loadTravelDates();
        loadBookingHistory();

        // Button Actions
        btnRooms.setOnClickListener(view ->
                startActivity(new Intent(DashboardActivity.this, RoomsActivity.class)));

        btnServices.setOnClickListener(view ->
                startActivity(new Intent(DashboardActivity.this, ServicesActivity.class)));

        btnProfile.setOnClickListener(view ->
                startActivity(new Intent(DashboardActivity.this, ProfileActivity.class)));

        btnManageProfile.setOnClickListener(view ->
                startActivity(new Intent(DashboardActivity.this, ManageProfileActivity.class)));

        btnLogout.setOnClickListener(view -> {
            FirebaseAuth.getInstance().signOut();
            finish();
            startActivity(new Intent(DashboardActivity.this, LoginActivity.class));
        });

        btnBrowseRooms.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, BrowseRoomsActivity.class)));

        btnBrowseServices.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, BrowseServicesActivity.class)));
    }

    private void loadAttractions() {
        dbAttractions.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                attractionList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Attraction attraction = data.getValue(Attraction.class);
                    if (attraction != null) attractionList.add(attraction);
                }
                attractionAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }

    private void loadTravelDates() {
        dbUser.child("travelDates").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()) {
                    String start = snapshot.child("startDate").getValue(String.class);
                    String end = snapshot.child("endDate").getValue(String.class);
                    txtTravelDates.setText("From: " + start + " → To: " + end);
                } else {
                    txtTravelDates.setText("No upcoming trips");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                txtTravelDates.setText("Error loading travel dates");
            }
        });
    }

    private void loadBookingHistory() {
        dbUser.child("bookings").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                bookingList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Booking booking = data.getValue(Booking.class);
                    if (booking != null) bookingList.add(booking);
                }
                bookingHistoryAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(DashboardActivity.this, "Failed to load bookings", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
