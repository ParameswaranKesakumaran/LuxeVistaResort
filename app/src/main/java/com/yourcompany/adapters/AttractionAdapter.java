package com.yourcompany.luxevistaresort.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.yourcompany.luxevistaresort.models.Attraction;
import com.yourcompany.luxevistaresort.R;// உங்கள் app package-க்கு


import java.util.List;

public class AttractionAdapter extends RecyclerView.Adapter<AttractionAdapter.AttractionViewHolder> {

    private final Context context;
    private final List<Attraction> attractionList;

    public AttractionAdapter(Context context, List<Attraction> attractionList) {
        this.context = context;
        this.attractionList = attractionList;
    }

    @NonNull
    @Override
    public AttractionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_attraction, parent, false);
        return new AttractionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AttractionViewHolder holder, int position) {
        Attraction attraction = attractionList.get(position);

        holder.txtName.setText(attraction.getName());
        holder.txtDescription.setText(attraction.getDescription());
        holder.txtLocation.setText("📍 " + attraction.getLocation());

        // Load image using Glide
        Glide.with(context)
                .load(attraction.getImageUrl())
                .placeholder(R.drawable.placeholder) // Make sure placeholder exists in drawable
                .into(holder.imgAttraction);
    }

    @Override
    public int getItemCount() {
        return attractionList.size();
    }

    public static class AttractionViewHolder extends RecyclerView.ViewHolder {
        ImageView imgAttraction;
        TextView txtName, txtDescription, txtLocation;

        public AttractionViewHolder(@NonNull View itemView) {
            super(itemView);
            imgAttraction = itemView.findViewById(R.id.imgAttraction);
            txtName = itemView.findViewById(R.id.txtName);
            txtDescription = itemView.findViewById(R.id.txtDescription);
            txtLocation = itemView.findViewById(R.id.txtLocation);
        }
    }
}
