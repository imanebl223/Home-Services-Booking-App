package com.example.servicesapp.ui.services;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.servicesapp.R;
import com.example.servicesapp.data.model.Service;

import java.util.List;

public class ServicesAdapter extends ListAdapter<Service, ServicesAdapter.ServiceViewHolder> {
    
    private final OnServiceClickListener onServiceClickListener;
    
    public interface OnServiceClickListener {
        void onServiceClick(Service service);
    }
    
    public ServicesAdapter(OnServiceClickListener onServiceClickListener) {
        super(new ServiceDiffCallback());
        this.onServiceClickListener = onServiceClickListener;
    }
    
    @NonNull
    @Override
    public ServiceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_service, parent, false);
        return new ServiceViewHolder(view, onServiceClickListener);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ServiceViewHolder holder, int position) {
        holder.bind(getItem(position));
    }
    
    public void submitList(List<Service> services) {
        super.submitList(services);
    }
    
    static class ServiceViewHolder extends RecyclerView.ViewHolder {
        private final ImageView ivServiceIcon;
        private final TextView tvServiceName;
        private final TextView tvServiceDescription;
        private final OnServiceClickListener onServiceClickListener;
        
        public ServiceViewHolder(@NonNull View itemView, OnServiceClickListener onServiceClickListener) {
            super(itemView);
            this.onServiceClickListener = onServiceClickListener;
            ivServiceIcon = itemView.findViewById(R.id.ivServiceIcon);
            tvServiceName = itemView.findViewById(R.id.tvServiceName);
            tvServiceDescription = itemView.findViewById(R.id.tvServiceDescription);
        }
        
        public void bind(Service service) {
            tvServiceName.setText(service.getName());
            tvServiceDescription.setText(service.getDescription());
            
            // Load service icon if available
            if (service.getIconUrl() != null && !service.getIconUrl().isEmpty()) {
                Glide.with(itemView.getContext())
                        .load(service.getIconUrl())
                        .into(ivServiceIcon);
            }
            
            itemView.setOnClickListener(v -> {
                if (onServiceClickListener != null) {
                    onServiceClickListener.onServiceClick(service);
                }
            });
        }
    }
    
    private static class ServiceDiffCallback extends DiffUtil.ItemCallback<Service> {
        @Override
        public boolean areItemsTheSame(@NonNull Service oldItem, @NonNull Service newItem) {
            return oldItem.getId().equals(newItem.getId());
        }
        
        @Override
        public boolean areContentsTheSame(@NonNull Service oldItem, @NonNull Service newItem) {
            return oldItem.getName().equals(newItem.getName()) &&
                    oldItem.getDescription().equals(newItem.getDescription());
        }
    }
} 