package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class AdminExpenseResponse {

    private final Long id;
    private final String userName;
    private final String userEmail;
    private final BigDecimal amount;
    private final String category;
    private final LocalDate expenseDate;

    public AdminExpenseResponse(Long id, String userName, String userEmail,
                                BigDecimal amount, String category, LocalDate expenseDate) {
        this.id = id;
        this.userName = userName;
        this.userEmail = userEmail;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
    }

    public Long getId() { return id; }
    public String getUserName() { return userName; }
    public String getUserEmail() { return userEmail; }
    public BigDecimal getAmount() { return amount; }
    public String getCategory() { return category; }
    public LocalDate getExpenseDate() { return expenseDate; }
}