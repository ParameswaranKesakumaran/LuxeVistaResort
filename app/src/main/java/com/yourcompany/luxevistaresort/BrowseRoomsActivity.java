package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import com.yourcompany.luxevistaresort.adapters.RoomAdapter;
import com.yourcompany.luxevistaresort.models.Room;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BrowseRoomsActivity extends AppCompatActivity {

    private RecyclerView recyclerRooms;
    private RoomAdapter adapter;
    private List<Room> roomList = new ArrayList<>();
    private DatabaseReference roomsRef, bookingRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_rooms);

        recyclerRooms = findViewById(R.id.recyclerRooms);
        recyclerRooms.setLayoutManager(new LinearLayoutManager(this));

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        roomsRef = FirebaseDatabase.getInstance().getReference("rooms");
        bookingRef = FirebaseDatabase.getInstance().getReference("rooms_bookings");

        roomsRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                roomList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Room room = data.getValue(Room.class);
                    if (room != null) roomList.add(room);
                }

                adapter = new RoomAdapter(BrowseRoomsActivity.this, roomList, room -> bookRoom(room));
                recyclerRooms.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(BrowseRoomsActivity.this, "Failed to load rooms", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void bookRoom(Room room) {
        Map<String, Object> booking = new HashMap<>();
        booking.put("userId", userId);
        booking.put("roomId", room.getId());
        booking.put("roomName", room.getRoomName());
        booking.put("timestamp", System.currentTimeMillis());

        bookingRef.push().setValue(booking)
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(BrowseRoomsActivity.this, "Room booked successfully!", Toast.LENGTH_SHORT).show()
                )
                .addOnFailureListener(e ->
                        Toast.makeText(BrowseRoomsActivity.this, "Booking failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
