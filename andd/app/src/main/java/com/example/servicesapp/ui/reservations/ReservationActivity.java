package com.example.servicesapp.ui.reservations;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.servicesapp.databinding.ActivityReservationBinding;
import com.example.servicesapp.data.model.Employee;
import com.example.servicesapp.viewmodel.ReservationViewModel;

import dagger.hilt.android.AndroidEntryPoint;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

@AndroidEntryPoint
public class ReservationActivity extends AppCompatActivity {
    
    private static final String TAG = "ReservationActivity";
    private ActivityReservationBinding binding;
    private ReservationViewModel viewModel;
    private EmployeesAdapter employeesAdapter;
    private Employee selectedEmployee;
    private String selectedDateTime;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReservationBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        
        viewModel = new ViewModelProvider(this).get(ReservationViewModel.class);
        
        setupRecyclerView();
        setupUI();
        observeViewModel();
        
        // Check if we received employees from ServicesActivity
        @SuppressWarnings("unchecked")
        List<Employee> employees = (List<Employee>) getIntent().getSerializableExtra("employees_list");
        if (employees != null) {
            Log.d(TAG, "Received " + employees.size() + " employees from intent");
            viewModel.setEmployees(employees);
        } else {
            Log.d(TAG, "No employees received from intent");
            // Load user's reservations
            viewModel.loadUserReservations(1L); // TODO: Get actual user ID
        }
    }
    
    private void setupRecyclerView() {
        employeesAdapter = new EmployeesAdapter(employee -> {
            selectedEmployee = employee;
            binding.tvSelectedEmployee.setText("Selected: " + employee.getName());
            Log.d(TAG, "Selected employee: " + employee.getName());
        });
        
        binding.recyclerViewEmployees.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerViewEmployees.setAdapter(employeesAdapter);
    }
    
    private void setupUI() {
        binding.btnSelectDateTime.setOnClickListener(v -> {
            showDateTimePicker();
        });
        
        binding.btnCreateReservation.setOnClickListener(v -> {
            if (selectedEmployee != null && selectedDateTime != null) {
                viewModel.createReservation(selectedEmployee, selectedDateTime);
            } else {
                Toast.makeText(this, "Please select employee and date/time", Toast.LENGTH_SHORT).show();
            }
        });
    }
    
    private void showDateTimePicker() {
        Calendar calendar = Calendar.getInstance();
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    TimePickerDialog timePickerDialog = new TimePickerDialog(
                            this,
                            (timeView, hourOfDay, minute) -> {
                                calendar.set(year, month, dayOfMonth, hourOfDay, minute);
                                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault());
                                selectedDateTime = dateFormat.format(calendar.getTime());
                                binding.tvSelectedDateTime.setText("Selected: " + selectedDateTime);
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                    );
                    timePickerDialog.show();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }
    
    private void observeViewModel() {
        viewModel.getEmployees().observe(this, employees -> {
            if (employees != null) {
                Log.d(TAG, "Employees loaded: " + employees.size());
                employeesAdapter.submitList(employees);
                if (employees.isEmpty()) {
                    Toast.makeText(this, "No employees available for this service", Toast.LENGTH_SHORT).show();
                }
            } else {
                Log.d(TAG, "Employees list is null");
            }
        });
        
        viewModel.getReservations().observe(this, reservations -> {
            // Handle reservations list if needed
        });
        
        viewModel.getCreateReservationResult().observe(this, result -> {
            if (result != null) {
                if (result.isSuccess()) {
                    Toast.makeText(this, "Reservation created successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Failed to create reservation: " + result.getError(), Toast.LENGTH_SHORT).show();
                }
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