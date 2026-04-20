package com.task.backend.controller;

import com.task.backend.entity.User;
import com.task.backend.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepo repo;

    @PostMapping("/login")
    public User login(@RequestBody User req) {
        User user = repo.findByUsername(req.username);

        if(user != null && user.password.equals(req.password)){
            return user;
        }
        throw new RuntimeException("Invalid");
    }
}
