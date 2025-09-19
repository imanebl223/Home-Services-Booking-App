package com.example.servicesapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.servicesapp.data.model.User;
import com.example.servicesapp.data.repository.AuthRepository;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class LoginViewModel extends ViewModel {
    
    private final AuthRepository authRepository;
    private final MutableLiveData<AuthResult> loginResult = new MutableLiveData<>();
    
    @Inject
    public LoginViewModel(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }
    
    public LiveData<AuthResult> getLoginResult() {
        return loginResult;
    }
    
    public void login(String email, String password) {
        authRepository.login(email, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess(User user) {
                loginResult.postValue(new AuthResult(true, user, null));
            }
            
            @Override
            public void onError(String error) {
                loginResult.postValue(new AuthResult(false, null, error));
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