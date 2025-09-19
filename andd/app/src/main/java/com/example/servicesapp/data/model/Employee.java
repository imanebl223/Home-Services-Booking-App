package com.example.servicesapp.data.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;

public class Employee implements Serializable {
    @SerializedName("id")
    private Long id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("phoneNumber")
    private String phoneNumber;
    
    @SerializedName("service")
    private Service service;

    public Employee() {
    }

    public Employee(Long id, String name, String phoneNumber, Service service) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.service = service;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Service getService() {
        return service;
    }

    public void setService(Service service) {
        this.service = service;
    }

    @Override
    public String toString() {
        return name; // This is important for the Spinner to display the employee's name
    }
} 