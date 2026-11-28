package com.krishna.expense_tracker_system.controller;

import com.krishna.expense_tracker_system.dto.DashboardResponse;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.service.DashboardService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping
    public ResponseEntity<DashboardResponse> getDashboard(HttpSession session){
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null){
            throw new UnauthorizedException("Not logged in");
        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(dashboardService
                        .getDashboard(userId));
    }
}
