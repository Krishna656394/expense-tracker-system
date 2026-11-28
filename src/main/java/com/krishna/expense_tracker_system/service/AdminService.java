package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.AdminExpenseResponse;
import com.krishna.expense_tracker_system.dto.UserResponse;
import com.krishna.expense_tracker_system.entity.Expense;
import com.krishna.expense_tracker_system.entity.Role;
import com.krishna.expense_tracker_system.entity.User;
import com.krishna.expense_tracker_system.exception.ForbiddenException;
import com.krishna.expense_tracker_system.exception.ResourceNotFoundException;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.repository.ExpenseRepository;
import com.krishna.expense_tracker_system.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;

    public AdminService(UserRepository userRepository, ExpenseRepository expenseRepository) {
        this.userRepository = userRepository;
        this.expenseRepository = expenseRepository;
    }

    private void checkAdmin(Long userId) {
        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new UnauthorizedException("User Not Exist"));

        if (user.getRole() != Role.ADMIN) {
            throw new ForbiddenException("Admin access only");
        }
    }

    public List<UserResponse> getAllUsers(Long adminId) {
        checkAdmin(adminId);

        List<User> users = userRepository.findAll();
        List<UserResponse> userResponses = new ArrayList<>();
        for (User user : users) {
            userResponses.add(toResponse(user));
        }
        return userResponses;
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name()
        );
    }

    @Transactional
    public void deleteUser(Long adminId, Long userId) {
        checkAdmin(adminId);

        if (adminId.equals(userId)) {
            throw new IllegalArgumentException("Admin cannot delete own account");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        expenseRepository.deleteByUserId(userId);
        userRepository.delete(user);
    }

    public List<AdminExpenseResponse> getAllExpenses(Long adminId) {
        checkAdmin(adminId);

        List<Expense> expenses = expenseRepository.findAllWithUser();
        List<AdminExpenseResponse> responses = new ArrayList<>();
        for (Expense expense : expenses) {
            responses.add(new AdminExpenseResponse(
                    expense.getId(),
                    expense.getUser().getName(),
                    expense.getUser().getEmail(),
                    expense.getAmount(),
                    expense.getCategory(),
                    expense.getExpenseDate()
            ));
        }
        return responses;
    }


}