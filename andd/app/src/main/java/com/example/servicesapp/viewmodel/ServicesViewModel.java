package com.example.servicesapp.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.servicesapp.data.model.Employee;
import com.example.servicesapp.data.model.Service;
import com.example.servicesapp.data.repository.ServicesRepository;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class ServicesViewModel extends ViewModel {
    
    private final ServicesRepository servicesRepository;
    private final MutableLiveData<List<Service>> services = new MutableLiveData<>();
    private final MutableLiveData<List<Employee>> employees = new MutableLiveData<>();
    private final MutableLiveData<String> error = new MutableLiveData<>();
    private final MutableLiveData<String> backendTestResult = new MutableLiveData<>();
    
    private Long selectedServiceId;
    
    @Inject
    public ServicesViewModel(ServicesRepository servicesRepository) {
        this.servicesRepository = servicesRepository;
    }
    
    public LiveData<List<Service>> getServices() {
        return services;
    }
    
    public LiveData<List<Employee>> getEmployees() {
        return employees;
    }
    
    public LiveData<String> getError() {
        return error;
    }
    
    public LiveData<String> getBackendTestResult() {
        return backendTestResult;
    }
    
    public Long getSelectedServiceId() {
        return selectedServiceId;
    }
    
    public void testBackendConnection() {
        servicesRepository.testBackendConnection(new ServicesRepository.TestCallback() {
            @Override
            public void onSuccess(String result) {
                backendTestResult.postValue(result);
            }
            
            @Override
            public void onError(String errorMessage) {
                error.postValue("Backend test failed: " + errorMessage);
            }
        });
    }
    
    public void loadServices() {
        servicesRepository.getAllServices(new ServicesRepository.ServicesCallback() {
            @Override
            public void onSuccess(List<Service> servicesList) {
                services.postValue(servicesList);
            }
            
            @Override
            public void onError(String errorMessage) {
                error.postValue(errorMessage);
            }
        });
    }
    
    public void loadEmployeesForService(Long serviceId) {
        selectedServiceId = serviceId;
        servicesRepository.getEmployeesByService(serviceId, new ServicesRepository.EmployeesCallback() {
            @Override
            public void onSuccess(List<Employee> employeesList) {
                employees.postValue(employeesList);
            }
            
            @Override
            public void onError(String errorMessage) {
                error.postValue(errorMessage);
            }
        });
    }
} 