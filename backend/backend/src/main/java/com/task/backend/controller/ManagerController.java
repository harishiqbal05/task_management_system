package com.task.backend.controller;

import com.task.backend.entity.Project;
import com.task.backend.entity.Task;
import com.task.backend.repository.ProjectRepo;
import com.task.backend.repository.TaskRepo;
import com.task.backend.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/manager")
@CrossOrigin
public class ManagerController {

    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private ProjectRepo projectRepo;

    @Autowired
    private UserRepo userRepo;

    public ManagerController(ProjectRepo projectRepo) {
        this.projectRepo = projectRepo;
    }

    @GetMapping("/projects")
    public List<Project> getProjects() {
        return projectRepo.findAll();
    }

    @GetMapping("/employees")
    public List getEmployees() {
        return userRepo.findByRole("EMPLOYEE");
    }

    @GetMapping("/employees/tasktype/{taskType}")
    public List getEmployeesByTaskType(@PathVariable String taskType) {
        return userRepo.findByRoleAndEmployeeRole("EMPLOYEE", taskType);
    }

    @PostMapping("/task")
    public Task assign(@RequestBody Task t) {
        t.status = "TODO";
        t.createdAt = LocalDateTime.now();
        t.updatedAt = LocalDateTime.now();
        return taskRepo.save(t);
    }

    @GetMapping("/tasks")
    public List getTasks() {
        return taskRepo.findAll();
    }

    @GetMapping("/tasks/project/{projectId}")
    public List getTasksByProject(@PathVariable Long projectId) {
        return taskRepo.findByProjectId(projectId);
    }
}