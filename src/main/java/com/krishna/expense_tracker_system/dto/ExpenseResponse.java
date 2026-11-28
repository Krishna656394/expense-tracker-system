package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseResponse {

    private final Long id;

    private final BigDecimal amount;

    private final String category;

    private final LocalDate expenseDate;

    public ExpenseResponse(Long id, BigDecimal amount, String category, LocalDate expenseDate) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

}
