package com.example.servicesapp.ui.reservations;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.servicesapp.databinding.ActivityMyReservationsBinding;
import com.example.servicesapp.data.model.Reservation;
import com.example.servicesapp.viewmodel.ReservationViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MyReservationsActivity extends AppCompatActivity {
    
    private ActivityMyReservationsBinding binding;
    private ReservationViewModel viewModel;
    private ReservationsAdapter reservationsAdapter;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMyReservationsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        viewModel = new ViewModelProvider(this).get(ReservationViewModel.class);
        
        setupRecyclerView();
        setupUI();
        observeViewModel();
        
        // Load user's reservations
        viewModel.loadUserReservations(1L); // TODO: Get actual user ID
    }
    
    private void setupRecyclerView() {
        reservationsAdapter = new ReservationsAdapter(
            reservation -> {
                // Handle reservation click - show update dialog
                showUpdateReservationDialog(reservation);
            },
            reservation -> {
                // Handle delete click
                showDeleteConfirmationDialog(reservation);
            }
        );
        
        binding.recyclerViewReservations.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewReservations.setAdapter(reservationsAdapter);
    }
    
    private void setupUI() {
        binding.btnBack.setOnClickListener(v -> {
            finish();
        });
    }
    
    private void showUpdateReservationDialog(Reservation reservation) {
        // Create a simple dialog to update date/time
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("Update Reservation");
        builder.setMessage("Do you want to update the date/time for this reservation?");
        
        builder.setPositiveButton("Update", (dialog, which) -> {
            // For now, we'll just update the status to show it works
            // In a full implementation, you'd open a date/time picker
            reservation.setStatus("UPDATED");
            viewModel.updateReservation(reservation);
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
    
    private void showDeleteConfirmationDialog(Reservation reservation) {
        new AlertDialog.Builder(this)
            .setTitle("Delete Reservation")
            .setMessage("Are you sure you want to delete this reservation?")
            .setPositiveButton("Delete", (dialog, which) -> {
                viewModel.deleteReservation(reservation.getId());
            })
            .setNegativeButton("Cancel", null)
            .show();
    }
    
    private void observeViewModel() {
        viewModel.getReservations().observe(this, reservations -> {
            if (reservations != null) {
                reservationsAdapter.submitList(reservations);
            }
        });
        
        viewModel.getDeleteReservationResult().observe(this, result -> {
            if (result != null) {
                if (result.isSuccess()) {
                    Toast.makeText(this, "Reservation deleted successfully!", Toast.LENGTH_SHORT).show();
                    // Reload reservations
                    viewModel.loadUserReservations(1L);
                } else {
                    Toast.makeText(this, "Failed to delete reservation: " + result.getError(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        
        viewModel.getUpdateReservationResult().observe(this, result -> {
            if (result != null) {
                if (result.isSuccess()) {
                    Toast.makeText(this, "Reservation updated successfully!", Toast.LENGTH_SHORT).show();
                    // Reload reservations
                    viewModel.loadUserReservations(1L);
                } else {
                    Toast.makeText(this, "Failed to update reservation: " + result.getError(), Toast.LENGTH_SHORT).show();
                }
            }
        });
        
        viewModel.getError().observe(this, error -> {
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }
} 