package com.example.servicesapp.data.model;

import com.google.gson.annotations.SerializedName;

public class Reservation {
    @SerializedName("id")
    private Long id;
    
    @SerializedName("user")
    private User user;
    
    @SerializedName("employee")
    private Employee employee;
    
    @SerializedName("dateTime")
    private String dateTime;
    
    @SerializedName("status")
    private String status;

    public Reservation() {
    }

    public Reservation(Long id, User user, Employee employee, String dateTime, String status) {
        this.id = id;
        this.user = user;
        this.employee = employee;
        this.dateTime = dateTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Employee getEmployee() {
        return employee;
    }

    public void setEmployee(Employee employee) {
        this.employee = employee;
    }

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
} 