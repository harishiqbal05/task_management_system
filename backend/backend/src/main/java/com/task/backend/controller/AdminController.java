package com.task.backend.controller;

import com.task.backend.entity.Project;
import com.task.backend.entity.Task;
import com.task.backend.entity.User;
import com.task.backend.repository.ProjectRepo;
import com.task.backend.repository.TaskRepo;
import com.task.backend.repository.UserRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.MediaType;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")
public class AdminController {
    
    private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private TaskRepo taskRepo;

    @PostMapping("/user")
    public User addUser(@RequestBody User u) {
        return userRepo.save(u);
    }

    @PutMapping("/user/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User u) {
        Optional<User> existing = userRepo.findById(id);
        if (existing.isPresent()) {
            User user = existing.get();
            user.username = u.username;
            user.password = u.password;
            user.role = u.role;
            user.employeeRole = u.employeeRole;
            user.email = u.email;
            user.fullName = u.fullName;
            return userRepo.save(user);
        }
        throw new RuntimeException("User not found");
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {
        Optional<User> existing = userRepo.findById(id);
        if (existing.isPresent()) {
            userRepo.deleteById(id);
            return "User deleted";
        }
        throw new RuntimeException("User not found");
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userRepo.findAll();
    }

    @GetMapping("/users/role/{role}")
    public List<User> getUsersByRole(@PathVariable String role) {
        return userRepo.findByRole(role);
    }

    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Long id) {
        Optional<User> user = userRepo.findById(id);
        return user.orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/project")
    public Project addProject(@RequestBody Project p) {
        logger.info("Received project creation request: {}", p);
        if (p.name == null || p.name.trim().isEmpty()) {
            throw new RuntimeException("Project name is required");
        }
        Project saved = projectRepo.save(p);
        logger.info("Project created successfully: {}", saved);
        return saved;
    }

    @PutMapping("/project/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project p) {
        Optional<Project> existing = projectRepo.findById(id);
        if (existing.isPresent()) {
            Project project = existing.get();
            project.name = p.name;
            return projectRepo.save(project);
        }
        throw new RuntimeException("Project not found");
    }

    @DeleteMapping("/project/{id}")
    public String deleteProject(@PathVariable Long id) {
        Optional<Project> existing = projectRepo.findById(id);
        if (existing.isPresent()) {
            projectRepo.deleteById(id);
            return "Project deleted";
        }
        throw new RuntimeException("Project not found");
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return projectRepo.findAll();
    }

    @GetMapping("/project/{id}")
    public Project getProject(@PathVariable Long id) {
        Optional<Project> project = projectRepo.findById(id);
        return project.orElseThrow(() -> new RuntimeException("Project not found"));
    }

    @GetMapping("/tasks")
    public List getAllTasks() {
        return taskRepo.findAll();
    }
}