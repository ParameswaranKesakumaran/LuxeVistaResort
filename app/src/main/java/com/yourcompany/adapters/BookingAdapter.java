package com.yourcompany.luxevistaresort.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.FirebaseDatabase;
import com.yourcompany.luxevistaresort.R;
import com.yourcompany.luxevistaresort.models.Booking;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private final Context context;
    private final List<Booking> bookingList;

    public BookingAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookingList.get(position);

        holder.txtRoomName.setText(booking.itemName);
        holder.txtTravelDate.setText(booking.travelDate);
        holder.txtDays.setText(booking.days + " Nights");
        holder.txtPrice.setText("LKR " + booking.totalPrice);

        if ("Cancelled".equalsIgnoreCase(booking.status)) {
            holder.btnCancelBooking.setEnabled(false);
            holder.btnCancelBooking.setText("Cancelled");
        } else {
            holder.btnCancelBooking.setEnabled(true);
            holder.btnCancelBooking.setText("Cancel");
            holder.btnCancelBooking.setOnClickListener(v -> new AlertDialog.Builder(context)
                    .setTitle("Cancel Booking?")
                    .setMessage("Do you want to cancel this booking?")
                    .setPositiveButton("Yes", (dialog, which) -> {
                        FirebaseDatabase.getInstance().getReference("bookings")
                                .child(booking.bookingId)
                                .child("status")
                                .setValue("Cancelled")
                                .addOnSuccessListener(aVoid -> {
                                    Toast.makeText(context, "Booking Cancelled!", Toast.LENGTH_SHORT).show();
                                    booking.status = "Cancelled";
                                    notifyItemChanged(position);
                                })
                                .addOnFailureListener(e ->
                                        Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                    })
                    .setNegativeButton("No", null)
                    .show());
        }
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView txtRoomName, txtTravelDate, txtDays, txtPrice;
        Button btnCancelBooking;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            txtRoomName = itemView.findViewById(R.id.txtRoomName);
            txtTravelDate = itemView.findViewById(R.id.txtTravelDate);
            txtDays = itemView.findViewById(R.id.txtDays);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            btnCancelBooking = itemView.findViewById(R.id.btnCancelBooking);
        }
    }
}
