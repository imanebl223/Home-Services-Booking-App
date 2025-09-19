package com.example.servicesapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.servicesapp.data.model.User;
import com.example.servicesapp.data.repository.AuthRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class RegisterViewModel extends ViewModel {
    
    private final AuthRepository authRepository;
    private final MutableLiveData<AuthResult> registerResult = new MutableLiveData<>();
    
    @Inject
    public RegisterViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }
    
    public LiveData<AuthResult> getRegisterResult() {
        return registerResult;
    }
    
    public void register(User user) {
        authRepository.register(user, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(User registeredUser) {
                registerResult.postValue(new AuthResult(true, registeredUser, null));
            }
            
            @Override
            public void onError(String error) {
                registerResult.postValue(new AuthResult(false, null, error));
            }
        });
    }
    
    public static class AuthResult {
        private final boolean success;
        private final User user;
        private final String error;
        
        public AuthResult(boolean success, User user, String error) {
            this.success = success;
            this.user = user;
            this.error = error;
        }
        
        public boolean isSuccess() {
            return success;
        }
        
        public User getUser() {
            return user;
        }
        
        public String getError() {
            return error;
        }
    }
} 