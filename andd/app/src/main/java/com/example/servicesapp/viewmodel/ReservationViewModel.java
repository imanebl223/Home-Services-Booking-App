package com.example.servicesapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.servicesapp.data.model.Employee;
import com.example.servicesapp.data.model.Reservation;
import com.example.servicesapp.data.model.User;
import com.example.servicesapp.data.repository.ReservationRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class ReservationViewModel extends ViewModel {
    
    private final ReservationRepository reservationRepository;
    private final MutableLiveData<List<Employee>> employees = new MutableLiveData<>();
    private final MutableLiveData<List<Reservation>> reservations = new MutableLiveData<>();
    private final MutableLiveData<ReservationResult> createReservationResult = new MutableLiveData<>();
    private final MutableLiveData<ReservationResult> deleteReservationResult = new MutableLiveData<>();
    private final MutableLiveData<ReservationResult> updateReservationResult = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();
    
    @Inject
    public ReservationViewModel(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }
    
    public LiveData<List<Employee>> getEmployees() {
        return employees;
    }
    
    public LiveData<List<Reservation>> getReservations() {
        return reservations;
    }
    
    public LiveData<ReservationResult> getCreateReservationResult() {
        return createReservationResult;
    }
    
    public LiveData<ReservationResult> getDeleteReservationResult() {
        return deleteReservationResult;
    }
    
    public LiveData<ReservationResult> getUpdateReservationResult() {
        return updateReservationResult;
    }
    
    public LiveData<String> getError() {
        return error;
    }
    
    public void setEmployees(List<Employee> employeesList) {
        employees.setValue(employeesList);
    }
    
    public void loadUserReservations(Long userId) {
        reservationRepository.getReservationsByUser(userId, new ReservationRepository.ReservationsListCallback() {
            @Override
            public void onSuccess(List<Reservation> reservationsList) {
                reservations.postValue(reservationsList);
            }
            
            @Override
            public void onError(String errorMessage) {
                error.postValue(errorMessage);
            }
        });
    }
    
    public void createReservation(Employee employee, String dateTime) {
        // TODO: Get actual user from session
        User user = new User();
        user.setId(1L);
        user.setUsername("test");
        user.setEmail("test@test.com");
        
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setEmployee(employee);
        reservation.setDateTime(dateTime);
        reservation.setStatus("PENDING");
        
        reservationRepository.createReservation(reservation, new ReservationRepository.ReservationCallback() {
            @Override
            public void onSuccess(Reservation createdReservation) {
                createReservationResult.postValue(new ReservationResult(true, createdReservation, null));
            }
            
            @Override
            public void onError(String errorMessage) {
                createReservationResult.postValue(new ReservationResult(false, null, errorMessage));
            }
        });
    }
    
    public void deleteReservation(Long reservationId) {
        reservationRepository.deleteReservation(reservationId, new ReservationRepository.ReservationCallback() {
            @Override
            public void onSuccess(Reservation deletedReservation) {
                deleteReservationResult.postValue(new ReservationResult(true, deletedReservation, null));
            }
            
            @Override
            public void onError(String errorMessage) {
                deleteReservationResult.postValue(new ReservationResult(false, null, errorMessage));
            }
        });
    }
    
    public void updateReservation(Reservation reservation) {
        reservationRepository.updateReservation(reservation, new ReservationRepository.ReservationCallback() {
            @Override
            public void onSuccess(Reservation updatedReservation) {
                updateReservationResult.postValue(new ReservationResult(true, updatedReservation, null));
            }
            
            @Override
            public void onError(String errorMessage) {
                updateReservationResult.postValue(new ReservationResult(false, null, errorMessage));
            }
        });
    }
    
    public static class ReservationResult {
        private final boolean success;
        private final Reservation reservation;
        private final String error;
        
        public ReservationResult(boolean success, Reservation reservation, String error) {
            this.success = success;
            this.reservation = reservation;
            this.error = error;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public Reservation getReservation() {
            return reservation;
        }
        
        public String getError() {
            return error;
        }
    }
} 