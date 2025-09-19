package com.example.servicesapp.ui.reservations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.servicesapp.R;
import com.example.servicesapp.data.model.Reservation;

public class ReservationsAdapter extends ListAdapter<Reservation, ReservationsAdapter.ReservationViewHolder> {

    private final OnReservationClickListener onReservationClickListener;
    private final OnReservationDeleteClickListener onReservationDeleteClickListener;

    public interface OnReservationClickListener {
        void onReservationClick(Reservation reservation);
    }

    public interface OnReservationDeleteClickListener {
        void onReservationDeleteClick(Reservation reservation);
    }

    public ReservationsAdapter(OnReservationClickListener onReservationClickListener,
                               OnReservationDeleteClickListener onReservationDeleteClickListener) {
        super(new ReservationDiffCallback());
        this.onReservationClickListener = onReservationClickListener;
        this.onReservationDeleteClickListener = onReservationDeleteClickListener;
    }

    @NonNull
    @Override
    public ReservationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_reservation, parent, false);
        return new ReservationViewHolder(view, onReservationClickListener, onReservationDeleteClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ReservationViewHolder holder, int position) {
        holder.bind(getItem(position));
    }

    static class ReservationViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvEmployeeName;
        private final TextView tvDateTime;
        private final Button btnUpdate;
        private final Button btnDelete;
        private final OnReservationClickListener onReservationClickListener;
        private final OnReservationDeleteClickListener onReservationDeleteClickListener;

        public ReservationViewHolder(@NonNull View itemView,
                                     OnReservationClickListener onReservationClickListener,
                                     OnReservationDeleteClickListener onReservationDeleteClickListener) {
            super(itemView);
            this.onReservationClickListener = onReservationClickListener;
            this.onReservationDeleteClickListener = onReservationDeleteClickListener;
            tvEmployeeName = itemView.findViewById(R.id.tvEmployeeName);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            btnUpdate = itemView.findViewById(R.id.btnUpdate);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

        public void bind(Reservation reservation) {
            if (reservation.getEmployee() != null && reservation.getEmployee().getName() != null) {
                tvEmployeeName.setText("Employee: " + reservation.getEmployee().getName());
            } else {
                tvEmployeeName.setText("Employee: Not assigned");
            }

            if (reservation.getDateTime() != null) {
                tvDateTime.setText("Date/Time: " + reservation.getDateTime());
            } else {
                tvDateTime.setText("Date/Time: Unknown");
            }

            btnUpdate.setOnClickListener(v -> {
                if (onReservationClickListener != null) {
                    onReservationClickListener.onReservationClick(reservation);
                }
            });

            btnDelete.setOnClickListener(v -> {
                if (onReservationDeleteClickListener != null) {
                    onReservationDeleteClickListener.onReservationDeleteClick(reservation);
                }
            });
        }
    }

    private static class ReservationDiffCallback extends DiffUtil.ItemCallback<Reservation> {
        @Override
        public boolean areItemsTheSame(@NonNull Reservation oldItem, @NonNull Reservation newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Reservation oldItem, @NonNull Reservation newItem) {
            return oldItem.getDateTime().equals(newItem.getDateTime());
        }
    }
}
