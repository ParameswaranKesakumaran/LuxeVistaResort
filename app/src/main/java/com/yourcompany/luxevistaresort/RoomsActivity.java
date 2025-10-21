package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yourcompany.luxevistaresort.adapters.RoomAdapter;
import com.yourcompany.luxevistaresort.models.Room;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private RoomAdapter adapter;
    private List<Room> roomList;
    private DatabaseReference roomRef;
    private DatabaseReference bookingRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rooms);

        recyclerView = findViewById(R.id.recyclerRooms);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        roomList = new ArrayList<>();
        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();

        adapter = new RoomAdapter(this, roomList, room -> bookRoom(room));
        recyclerView.setAdapter(adapter);

        roomRef = FirebaseDatabase.getInstance().getReference("rooms");
        bookingRef = FirebaseDatabase.getInstance().getReference("rooms_bookings");

        loadRoomsFromFirebase();
    }

    private void loadRoomsFromFirebase() {
        roomRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                roomList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Room room = dataSnapshot.getValue(Room.class);
                    if (room != null) {
                        roomList.add(room);
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(RoomsActivity.this, "Failed to load rooms!", Toast.LENGTH_SHORT).show();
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
                        Toast.makeText(RoomsActivity.this, "Room booked successfully!", Toast.LENGTH_SHORT).show()
                )
                .addOnFailureListener(e ->
                        Toast.makeText(RoomsActivity.this, "Failed to book room: " + e.getMessage(), Toast.LENGTH_SHORT).show()
                );
    }
}
