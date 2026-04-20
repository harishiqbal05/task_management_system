package com.task.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    public String title;
    public String description;
    public String status; // TODO, IN_PROGRESS, DONE

    public Long userId;
    public Long projectId;
    
    public String taskType; // FRONTEND, BACKEND, TESTER, DEVOPS, MARKETING, DESIGNER, OTHER
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;
}