package com.example.servicesapp.data.api;

import com.example.servicesapp.data.model.Employee;
import com.example.servicesapp.data.model.Reservation;
import com.example.servicesapp.data.model.Service;
import com.example.servicesapp.data.model.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {
    
    // Auth endpoints
    @POST("auth/register")
    Call<User> register(@Body User user);
    
    @POST("auth/login")
    Call<User> login(@Body User loginData);
    
    // Services endpoints
    @GET("services")
    Call<List<Service>> getAllServices();
    
    @GET("services/{id}/employees")
    Call<List<Employee>> getEmployeesByService(@Path("id") Long serviceId);
    
    @GET("services/test")
    Call<String> testBackend();
    
    // Reservations endpoints
    @POST("reservations")
    Call<Reservation> createReservation(@Body Reservation reservation);
    
    @GET("reservations/user/{userId}")
    Call<List<Reservation>> getReservationsByUser(@Path("userId") Long userId);
    

    
    @PUT("reservations/{id}")
    Call<Reservation> updateReservation(@Path("id") Long reservationId, @Body Reservation reservation);
    @DELETE("reservations/{id}")
    Call<Void> deleteReservation(@Path("id") Long id);

} 