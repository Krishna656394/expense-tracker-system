package com.krishna.expense_tracker_system.controller;

import com.krishna.expense_tracker_system.dto.ReportResponse;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.service.ReportService;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/summary")
    public ResponseEntity<ReportResponse> getReport(HttpSession session){
        Long userId = (Long) session.getAttribute("userId");
        if(userId == null)
            throw new UnauthorizedException("Not logged in");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(reportService
                        .getReport(userId));
    }
}
