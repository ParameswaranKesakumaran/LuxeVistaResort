package com.yourcompany.luxevistaresort;

import android.os.Bundle;
import android.widget.EditText;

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
import com.yourcompany.luxevistaresort.adapters.ServiceAdapter;
import com.yourcompany.luxevistaresort.models.Service;



import java.util.ArrayList;
import java.util.List;

public class ServicesActivity extends AppCompatActivity {

    private RecyclerView recyclerServices;
    private ServiceAdapter adapter;
    private List<Service> serviceList = new ArrayList<>();
    private EditText searchBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services);

        recyclerServices = findViewById(R.id.recyclerServices);
        searchBox = findViewById(R.id.searchBox);

        recyclerServices.setLayoutManager(new GridLayoutManager(this, 2));

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("services");
        ref.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                serviceList.clear();
                for (DataSnapshot ds : snapshot.getChildren()) {
                    Service service = ds.getValue(Service.class);
                    if (service != null) serviceList.add(service);
                }
                adapter = new ServiceAdapter(ServicesActivity.this, serviceList, FirebaseAuth.getInstance().getCurrentUser().getUid());
                recyclerServices.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {}
        });
    }
}
