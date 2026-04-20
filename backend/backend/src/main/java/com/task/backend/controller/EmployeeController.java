package com.task.backend.controller;

import com.task.backend.entity.Task;
import com.task.backend.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/employee")
@CrossOrigin
public class EmployeeController {

    @Autowired
    private TaskRepo repo;

    @GetMapping("/{id}")
    public List<Task> myTasks(@PathVariable Long id){
        return repo.findByUserId(id);
    }

    @PutMapping("/{taskId}")
    public Task update(@PathVariable Long taskId, @RequestParam String status){
        Task t = repo.findById(taskId).get();
        t.status = status;
        t.updatedAt = LocalDateTime.now();
        return repo.save(t);
    }
}
