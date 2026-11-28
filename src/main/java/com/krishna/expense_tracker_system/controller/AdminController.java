package com.krishna.expense_tracker_system.controller;

import com.krishna.expense_tracker_system.dto.AdminExpenseResponse;
import com.krishna.expense_tracker_system.dto.UserResponse;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> getAllUsers(HttpSession session) {
        Long adminId = (Long) session.getAttribute("userId");
        if (adminId == null) {
            throw new UnauthorizedException("Not logged in");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(adminService.getAllUsers(adminId));
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long id, HttpSession session) {
        Long adminId = (Long) session.getAttribute("userId");
        if (adminId == null) {
            throw new UnauthorizedException("Not logged in");
        }

        adminService.deleteUser(adminId, id);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("message", "User deleted successfully"));
    }

    @GetMapping("/expenses")
    public ResponseEntity<List<AdminExpenseResponse>> getAllExpenses(HttpSession session) {
        Long adminId = (Long) session.getAttribute("userId");
        if (adminId == null) {
            throw new UnauthorizedException("Not logged in");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(adminService.getAllExpenses(adminId));
    }
}