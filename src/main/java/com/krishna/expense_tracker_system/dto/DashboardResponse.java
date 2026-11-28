package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;

public class DashboardResponse {

    private final BigDecimal totalExpenses;
    private final BigDecimal thisMonthExpenses;
    private final BigDecimal monthlyBudget;
    private final BigDecimal remainingBudget;

    public DashboardResponse(BigDecimal totalExpenses,
                             BigDecimal thisMonthExpenses,
                             BigDecimal monthlyBudget,
                             BigDecimal remainingBudget) {
        this.totalExpenses = totalExpenses;
        this.thisMonthExpenses = thisMonthExpenses;
        this.monthlyBudget = monthlyBudget;
        this.remainingBudget = remainingBudget;
    }

    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }

    public BigDecimal getThisMonthExpenses() {
        return thisMonthExpenses;
    }

    public BigDecimal getMonthlyBudget() {
        return monthlyBudget;
    }

    public BigDecimal getRemainingBudget() {
        return remainingBudget;
    }
}