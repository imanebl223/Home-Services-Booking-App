package com.example.servicesapp.data.repository;

import com.example.servicesapp.data.api.ApiService;
import com.example.servicesapp.data.model.User;

import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@Singleton
public class AuthRepository {
    
    private final ApiService apiService;
    private final Executor executor;
    
    @Inject
    public AuthRepository(ApiService apiService) {
        this.apiService = apiService;
        this.executor = Executors.newSingleThreadExecutor();
    }
    
    public interface AuthCallback {
        void onSuccess(User user);
        void onError(String error);
    }
    
    public void register(User user, AuthCallback callback) {
        executor.execute(() -> {
            try {
                Response<User> response = apiService.register(user).execute();
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Registration failed: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
    
    public void login(String email, String password, AuthCallback callback) {
        executor.execute(() -> {
            try {
                User loginData = new User();
                loginData.setEmail(email);
                loginData.setPassword(password);
                
                Response<User> response = apiService.login(loginData).execute();
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Login failed: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
} 