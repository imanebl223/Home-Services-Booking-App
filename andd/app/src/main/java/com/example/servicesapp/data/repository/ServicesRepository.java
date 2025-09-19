package com.example.servicesapp.data.repository;

import android.util.Log;

import com.example.servicesapp.data.api.ApiService;
import com.example.servicesapp.data.model.Employee;
import com.example.servicesapp.data.model.Service;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Response;

@Singleton
public class ServicesRepository {
    
    private static final String TAG = "ServicesRepository";
    private final ApiService apiService;
    private final Executor executor;
    
    @Inject
    public ServicesRepository(ApiService apiService) {
        this.apiService = apiService;
        this.executor = Executors.newSingleThreadExecutor();
    }
    
    public interface ServicesCallback {
        void onSuccess(List<Service> services);
        void onError(String error);
    }
    
    public interface EmployeesCallback {
        void onSuccess(List<Employee> employees);
        void onError(String error);
    }
    
    public interface TestCallback {
        void onSuccess(String result);
        void onError(String error);
    }
    
    public void testBackendConnection(TestCallback callback) {
        executor.execute(() -> {
            try {
                Log.d(TAG, "Testing backend connection...");
                Response<String> response = apiService.testBackend().execute();
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "Backend test successful: " + response.body());
                    callback.onSuccess(response.body());
                } else {
                    String errorMsg = "Backend test failed: " + response.code();
                    Log.e(TAG, errorMsg);
                    callback.onError(errorMsg);
                }
            } catch (IOException e) {
                Log.e(TAG, "Network error testing backend", e);
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
    
    public void getAllServices(ServicesCallback callback) {
        executor.execute(() -> {
            try {
                Log.d(TAG, "Fetching all services...");
                Response<List<Service>> response = apiService.getAllServices().execute();
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "Services fetched successfully: " + response.body().size());
                    callback.onSuccess(response.body());
                } else {
                    String errorMsg = "Failed to fetch services: " + response.code();
                    if (response.errorBody() != null) {
                        try {
                            errorMsg += " - " + response.errorBody().string();
                        } catch (IOException e) {
                            Log.e(TAG, "Error reading error body", e);
                        }
                    }
                    Log.e(TAG, errorMsg);
                    callback.onError(errorMsg);
                }
            } catch (IOException e) {
                Log.e(TAG, "Network error fetching services", e);
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
    
    public void getEmployeesByService(Long serviceId, EmployeesCallback callback) {
        executor.execute(() -> {
            try {
                Log.d(TAG, "Fetching employees for service ID: " + serviceId);
                Response<List<Employee>> response = apiService.getEmployeesByService(serviceId).execute();
                if (response.isSuccessful() && response.body() != null) {
                    Log.d(TAG, "Employees fetched successfully: " + response.body().size());
                    callback.onSuccess(response.body());
                } else {
                    String errorMsg = "Failed to fetch employees: " + response.code();
                    if (response.errorBody() != null) {
                        try {
                            errorMsg += " - " + response.errorBody().string();
                        } catch (IOException e) {
                            Log.e(TAG, "Error reading error body", e);
                        }
                    }
                    Log.e(TAG, errorMsg);
                    callback.onError(errorMsg);
                }
            } catch (IOException e) {
                Log.e(TAG, "Network error fetching employees", e);
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
} 