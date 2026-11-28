package com.krishna.expense_tracker_system.controller;

import com.krishna.expense_tracker_system.dto.ExpenseRequest;
import com.krishna.expense_tracker_system.dto.ExpenseResponse;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.service.ExpenseService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    private Long getUserId(HttpSession session){
        Object userId = session.getAttribute("userId");
        if(userId == null){
            throw new UnauthorizedException("Not logged in");
        }
        return (Long) userId;
    }

    @PostMapping
    public ResponseEntity<ExpenseResponse> addExpense(
            @Valid @RequestBody ExpenseRequest request,
            HttpSession session){

        Long userId = getUserId(session);

        ExpenseResponse response = expenseService.addExpense(userId, request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponse>> getMyExpenses(HttpSession session){
        Long userId = getUserId(session);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService
                        .getMyExpenses(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponse> getExpense(HttpSession session, @PathVariable Long id){
        Long userId = getUserId(session);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService
                        .getExpense(userId, id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponse> updateExpense(
            @Valid @RequestBody
            ExpenseRequest request,
            @PathVariable Long id,
            HttpSession session){

        Long userId = getUserId(session);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService
                        .updateExpense(userId, id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteExpense(@PathVariable Long id, HttpSession session){
        Long userId = getUserId(session);
        expenseService.deleteExpense(userId, id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("message", "Expense Deleted Successfully"));
    }
}
