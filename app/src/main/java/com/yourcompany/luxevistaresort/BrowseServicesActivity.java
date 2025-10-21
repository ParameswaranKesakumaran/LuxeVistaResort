package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.*;
import com.google.firebase.auth.FirebaseAuth;
import com.yourcompany.luxevistaresort.adapters.ServiceAdapter;
import com.yourcompany.luxevistaresort.models.Service;



import java.util.ArrayList;
import java.util.List;


public class BrowseServicesActivity extends AppCompatActivity {
    private RecyclerView recyclerServices;
    private ServiceAdapter adapter;
    private List<Service> serviceList = new ArrayList<>();
    private DatabaseReference servicesRef;
    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_services);

        recyclerServices = findViewById(R.id.recyclerServices);
        recyclerServices.setLayoutManager(new LinearLayoutManager(this));

        userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        servicesRef = FirebaseDatabase.getInstance().getReference("services");

        servicesRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                serviceList.clear();
                for (DataSnapshot data : snapshot.getChildren()) {
                    Service service = data.getValue(Service.class);
                    serviceList.add(service);
                }
                adapter = new ServiceAdapter(BrowseServicesActivity.this, serviceList, userId);
                recyclerServices.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}
