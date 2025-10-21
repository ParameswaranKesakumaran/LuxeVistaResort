package com.yourcompany.luxevistaresort.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.yourcompany.luxevistaresort.R;
import com.yourcompany.luxevistaresort.models.Room;

import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    private Context context;
    private List<Room> roomList;
    private OnBookClickListener bookClickListener;

    public interface OnBookClickListener {
        void onBookClick(Room room);
    }

    public RoomAdapter(Context context, List<Room> roomList, OnBookClickListener listener) {
        this.context = context;
        this.roomList = roomList;
        this.bookClickListener = listener;
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);

        holder.txtName.setText(room.getRoomName());
        holder.txtRoomPrice.setText("LKR " + room.getRoomPrice());

        Glide.with(context)
                .load(room.getRoomImage())
                .into(holder.imgRoom);

        holder.btnBookRoom.setOnClickListener(v -> bookClickListener.onBookClick(room));
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtRoomPrice;
        ImageView imgRoom;
        Button btnBookRoom;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtName);
            txtRoomPrice = itemView.findViewById(R.id.txtRoomPrice);
            imgRoom = itemView.findViewById(R.id.imgRoom);
            btnBookRoom = itemView.findViewById(R.id.btnBookRoom);
        }
    }
}
