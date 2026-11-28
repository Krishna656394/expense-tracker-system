package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.DashboardResponse;
import com.krishna.expense_tracker_system.dto.ExpenseRequest;
import com.krishna.expense_tracker_system.dto.ExpenseResponse;
import com.krishna.expense_tracker_system.entity.Expense;
import com.krishna.expense_tracker_system.entity.User;
import com.krishna.expense_tracker_system.exception.ResourceNotFoundException;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.repository.ExpenseRepository;
import com.krishna.expense_tracker_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExpenseService {

    private final UserRepository userRepository;
    private final ExpenseRepository expenseRepository;

    public ExpenseService(UserRepository userRepository,
                          ExpenseRepository expenseRepository) {

        this.userRepository = userRepository;
        this.expenseRepository = expenseRepository;
    }

    public ExpenseResponse addExpense(Long userId, ExpenseRequest request){
        User user = userRepository.findById(userId)
                .orElseThrow(()->
                        new UnauthorizedException("User Not Exist"));

        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setCategory(request.getCategory());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setUser(user);
        expenseRepository.save(expense);

        return toResponse(expense);
    }

    public List<ExpenseResponse> getMyExpenses(Long userId){
        List<Expense> expenses = expenseRepository.findByUserIdOrderByExpenseDateDesc(userId);
        List<ExpenseResponse> responses = new ArrayList<>();
        for(Expense expense : expenses){
            responses.add(
                    toResponse(expense)
            );
        }
        return responses;
    }

    public ExpenseResponse getExpense(Long userId, Long id){
        Expense expense = expenseRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(()->
                    new ResourceNotFoundException("Expense Not Found")
                );

        return toResponse(expense);
    }

    public ExpenseResponse updateExpense(Long userId, Long id, ExpenseRequest request){

        Expense expense = expenseRepository.findByIdAndUserId(id, userId).orElseThrow(()->
                new ResourceNotFoundException("Expense Not Found")
        );
        expense.setExpenseDate(request.getExpenseDate());
        expense.setCategory(request.getCategory());
        expense.setAmount(request.getAmount());

        expenseRepository.save(expense);

        return toResponse(expense);
    }

    public void deleteExpense(Long userId, Long id){
        Expense expense = expenseRepository
                .findByIdAndUserId(id, userId)
                .orElseThrow(()->
                        new ResourceNotFoundException("Expense Not Found")
                );

        expenseRepository.delete(expense);
    }

    private ExpenseResponse toResponse(Expense expense){
        return new ExpenseResponse(
                expense.getId(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getExpenseDate()
        );
    }



}
