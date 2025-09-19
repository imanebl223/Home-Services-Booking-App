package com.example.servicesapp.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.servicesapp.databinding.ActivityMainBinding;
import com.example.servicesapp.ui.auth.LoginActivity;
import com.example.servicesapp.ui.services.ServicesActivity;
import com.example.servicesapp.ui.reservations.MyReservationsActivity;
import com.example.servicesapp.viewmodel.MainViewModel;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {
    
    private ActivityMainBinding binding;
    private MainViewModel viewModel;
    private SharedPreferences sharedPreferences;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        viewModel = new ViewModelProvider(this).get(MainViewModel.class);
        sharedPreferences = getSharedPreferences("ServicesApp", MODE_PRIVATE);
        
        setupUI();
        observeViewModel();
        checkLoginStatus();
    }
    
    private void setupUI() {
        binding.btnLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });
        
        binding.btnServices.setOnClickListener(v -> {
            startActivity(new Intent(this, ServicesActivity.class));
        });
        
        binding.btnReservations.setOnClickListener(v -> {
            startActivity(new Intent(this, MyReservationsActivity.class));
        });
        
        binding.btnLogout.setOnClickListener(v -> {
            logout();
        });
    }
    
    private void checkLoginStatus() {
        boolean isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false);
        if (isLoggedIn) {
            // User is logged in, hide login button and show logout
            binding.btnLogin.setVisibility(View.GONE);
            binding.btnLogout.setVisibility(View.VISIBLE);
            binding.tvWelcome.setVisibility(View.VISIBLE);
            String username = sharedPreferences.getString("username", "User");
            binding.tvWelcome.setText("Welcome, " + username + "!");
        } else {
            // User is not logged in, show login button and hide logout
            binding.btnLogin.setVisibility(View.VISIBLE);
            binding.btnLogout.setVisibility(View.GONE);
            binding.tvWelcome.setVisibility(View.GONE);
        }
    }
    
    private void logout() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        
        // Refresh UI
        checkLoginStatus();
        
        // Restart activity to refresh the state
        Intent intent = getIntent();
        finish();
        startActivity(intent);
    }
    
    private void observeViewModel() {
        // Observe any data changes if needed
    }
    
    @Override
    protected void onResume() {
        super.onResume();
        checkLoginStatus();
    }
} 