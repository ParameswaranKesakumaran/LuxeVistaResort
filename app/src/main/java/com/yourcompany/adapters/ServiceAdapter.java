package com.yourcompany.luxevistaresort.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.yourcompany.luxevistaresort.R;
import com.yourcompany.luxevistaresort.models.Service;



import java.util.List;

public class ServiceAdapter extends RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder> {
    private Context context;
    private List<Service> serviceList;
    private DatabaseReference bookingRef;
    private String userId;

    public ServiceAdapter(Context context, List<Service> serviceList, String userId) {
        this.context = context;
        this.serviceList = serviceList;
        this.userId = userId;
        bookingRef = FirebaseDatabase.getInstance().getReference("bookings").child(userId).child("bookedServices");
    }

    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        Service service = serviceList.get(position);
        holder.txtServiceName.setText(service.getServiceName());
        holder.txtServicePrice.setText("LKR " + service.getServicePrice());
        Glide.with(context).load(service.getServiceImage()).into(holder.imgService);

        holder.btnBookService.setOnClickListener(v -> {
            bookingRef.push().setValue(service);
            Toast.makeText(context, "Service booked successfully!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return serviceList.size();
    }

    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        TextView txtServiceName, txtServicePrice;
        ImageView imgService;
        Button btnBookService;

        ServiceViewHolder(@NonNull View itemView) {
            super(itemView);
            txtServiceName = itemView.findViewById(R.id.txtServiceName);
            txtServicePrice = itemView.findViewById(R.id.txtServicePrice);
            imgService = itemView.findViewById(R.id.imgService);
            btnBookService = itemView.findViewById(R.id.btnBookService);
        }
    }
}
