package com.example.servicesapp.ui.services;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.servicesapp.databinding.ActivityServicesBinding;
import com.example.servicesapp.ui.reservations.ReservationActivity;
import com.example.servicesapp.viewmodel.ServicesViewModel;

import dagger.hilt.android.AndroidEntryPoint;

import java.util.ArrayList;

@AndroidEntryPoint
public class ServicesActivity extends AppCompatActivity {
    
    private static final String TAG = "ServicesActivity";
    private ActivityServicesBinding binding;
    private ServicesViewModel viewModel;
    private ServicesAdapter servicesAdapter;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityServicesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        viewModel = new ViewModelProvider(this).get(ServicesViewModel.class);
        
        setupRecyclerView();
        setupUI();
        observeViewModel();
        
        // Test backend connection first
        viewModel.testBackendConnection();
        viewModel.loadServices();
    }
    
    private void setupRecyclerView() {
        servicesAdapter = new ServicesAdapter(service -> {
            // Handle service click - navigate to employees
            Log.d(TAG, "Service clicked: " + service.getName() + " (ID: " + service.getId() + ")");
            viewModel.loadEmployeesForService(service.getId());
        });
        
        binding.recyclerViewServices.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewServices.setAdapter(servicesAdapter);
    }
    
    private void setupUI() {
        binding.btnMyReservations.setOnClickListener(v -> {
            startActivity(new Intent(this, ReservationActivity.class));
        });
    }
    
    private void observeViewModel() {
        viewModel.getBackendTestResult().observe(this, result -> {
            if (result != null) {
                Log.d(TAG, "Backend test result: " + result);
                Toast.makeText(this, "Backend: " + result, Toast.LENGTH_SHORT).show();
            }
        });
        
        viewModel.getServices().observe(this, services -> {
            if (services != null) {
                Log.d(TAG, "Services loaded: " + services.size());
                servicesAdapter.submitList(services);
            } else {
                Log.d(TAG, "Services list is null");
            }
        });
        
        viewModel.getEmployees().observe(this, employees -> {
            if (employees != null && !employees.isEmpty()) {
                Log.d(TAG, "Employees loaded for service " + viewModel.getSelectedServiceId() + ": " + employees.size());
                // Navigate to reservation activity with selected service and employees
                Intent intent = new Intent(this, ReservationActivity.class);
                intent.putExtra("service_id", viewModel.getSelectedServiceId());
                intent.putExtra("employees_list", new ArrayList<>(employees));
                startActivity(intent);
            } else {
                Log.d(TAG, "No employees available for service " + viewModel.getSelectedServiceId());
                Toast.makeText(this, "No employees available for this service", Toast.LENGTH_SHORT).show();
            }
        });
        
        viewModel.getError().observe(this, error -> {
            if (error != null) {
                Log.e(TAG, "Error: " + error);
                Toast.makeText(this, error, Toast.LENGTH_SHORT).show();
            }
        });
    }
} 