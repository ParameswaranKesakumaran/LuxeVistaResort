package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.yourcompany.luxevistaresort.adapters.AttractionAdapter;
import com.yourcompany.luxevistaresort.models.Attraction;

import java.util.ArrayList;
import java.util.List;

public class AttractionsActivity extends AppCompatActivity {

    private RecyclerView recyclerAttractions;
    private AttractionAdapter adapter;
    private List<Attraction> attractionList;
    private DatabaseReference attractionRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attractions);

        recyclerAttractions = findViewById(R.id.recyclerAttractions);
        recyclerAttractions.setLayoutManager(new LinearLayoutManager(this));
        attractionList = new ArrayList<>();
        adapter = new AttractionAdapter(this, attractionList);
        recyclerAttractions.setAdapter(adapter);

        attractionRef = FirebaseDatabase.getInstance().getReference("attractions");
        loadAttractions();
    }

    private void loadAttractions() {
        attractionRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                attractionList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Attraction attraction = data.getValue(Attraction.class);
                    if (attraction != null) attractionList.add(attraction);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(AttractionsActivity.this, "Failed to load attractions", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
