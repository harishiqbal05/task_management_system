package com.task.backend.repository;

import com.task.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsername(String username);
    List<User> findByRole(String role);
    List<User> findByRoleAndEmployeeRole(String role, String employeeRole);
}