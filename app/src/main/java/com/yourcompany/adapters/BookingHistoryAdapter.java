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

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.yourcompany.luxevistaresort.R;
import com.yourcompany.luxevistaresort.models.Booking;

import java.util.List;

public class BookingHistoryAdapter extends RecyclerView.Adapter<BookingHistoryAdapter.BookingViewHolder> {

    private final Context context;
    private final List<Booking> bookingList;
    private final DatabaseReference bookingRef;

    public BookingHistoryAdapter(Context context, List<Booking> bookingList) {
        this.context = context;
        this.bookingList = bookingList;
        this.bookingRef = FirebaseDatabase.getInstance().getReference("bookings");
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

        holder.txtType.setText("Type: " + (booking.type != null ? booking.type : ""));
        holder.txtItem.setText(booking.itemName);
        holder.txtExtra.setText(booking.extra != null ? booking.extra : "");
        holder.txtQuantity.setText("Qty: " + booking.quantity);
        holder.txtPrice.setText("Total: LKR " + booking.totalPrice);

        if ("Cancelled".equalsIgnoreCase(booking.status)) {
            holder.btnCancelBooking.setEnabled(false);
            holder.btnCancelBooking.setText("Cancelled");
        } else {
            holder.btnCancelBooking.setOnClickListener(v ->
                    new AlertDialog.Builder(context)
                            .setTitle("Cancel Booking")
                            .setMessage("Are you sure you want to cancel this booking?")
                            .setPositiveButton("Yes", (dialog, which) -> {
                                bookingRef.child(booking.bookingId).child("status").setValue("Cancelled")
                                        .addOnSuccessListener(aVoid -> {
                                            Toast.makeText(context, "Booking Cancelled!", Toast.LENGTH_SHORT).show();
                                            booking.status = "Cancelled";
                                            notifyItemChanged(position);
                                        })
                                        .addOnFailureListener(e ->
                                                Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                            })
                            .setNegativeButton("No", null)
                            .show()
            );
        }
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    static class BookingViewHolder extends RecyclerView.ViewHolder {
        TextView txtType, txtItem, txtExtra, txtQuantity, txtPrice;
        Button btnCancelBooking;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            txtType = itemView.findViewById(R.id.txtType);
            txtItem = itemView.findViewById(R.id.txtItem);
            txtExtra = itemView.findViewById(R.id.txtExtra);
            txtQuantity = itemView.findViewById(R.id.txtQuantity);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            btnCancelBooking = itemView.findViewById(R.id.btnCancelBooking);
        }
    }
}
