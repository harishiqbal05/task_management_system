package com.task.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String username;
    public String password;
    public String role; // ADMIN, PROJECT_MANAGER, EMPLOYEE
    
    public String employeeRole; // FRONTEND, BACKEND, TESTER, DEVOPS, MARKETING, DESIGNER, OTHER
    public String email;
    public String fullName;
}