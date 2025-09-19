package com.example.servicesapp.data.repository;

import com.example.servicesapp.data.api.ApiService;
import com.example.servicesapp.data.model.Reservation;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import javax.inject.Inject;
import javax.inject.Singleton;

import retrofit2.Response;

@Singleton
public class ReservationRepository {

    private final ApiService apiService;
    private final Executor executor;

    @Inject
    public ReservationRepository(ApiService apiService) {
        this.apiService = apiService;
        this.executor = Executors.newSingleThreadExecutor();
    }

    // Modified to accept nullable Reservation (for delete)
    public interface ReservationCallback {
        void onSuccess(Reservation reservation);  // can pass null for delete success
        void onError(String error);
    }

    public interface ReservationsListCallback {
        void onSuccess(List<Reservation> reservations);
        void onError(String error);
    }

    public void createReservation(Reservation reservation, ReservationCallback callback) {
        executor.execute(() -> {
            try {
                Response<Reservation> response = apiService.createReservation(reservation).execute();
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to create reservation: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }

    public void getReservationsByUser(Long userId, ReservationsListCallback callback) {
        executor.execute(() -> {
            try {
                Response<List<Reservation>> response = apiService.getReservationsByUser(userId).execute();
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to fetch reservations: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }

    public void deleteReservation(Long reservationId, ReservationCallback callback) {
        executor.execute(() -> {
            try {
                Response<Void> response = apiService.deleteReservation(reservationId).execute();
                if (response.isSuccessful()) {
                    // No body returned on delete, so send null
                    callback.onSuccess(null);
                } else {
                    callback.onError("Failed to delete reservation: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }

    public void updateReservation(Reservation reservation, ReservationCallback callback) {
        executor.execute(() -> {
            try {
                Response<Reservation> response = apiService.updateReservation(reservation.getId(), reservation).execute();
                if (response.isSuccessful() && response.body() != null) {
                    callback.onSuccess(response.body());
                } else {
                    callback.onError("Failed to update reservation: " + response.code());
                }
            } catch (IOException e) {
                callback.onError("Network error: " + e.getMessage());
            }
        });
    }
}
