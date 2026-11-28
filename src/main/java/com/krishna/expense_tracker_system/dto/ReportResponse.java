package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;
import java.util.List;

public class ReportResponse {

    private final BigDecimal totalExpenses;
    private final String topCategory;
    private final List<CategoryTotal> categoryTotals;

    public ReportResponse(BigDecimal totalExpenses,
                          String topCategory,
                          List<CategoryTotal> categoryTotals) {

        this.totalExpenses = totalExpenses;
        this.topCategory = topCategory;
        this.categoryTotals = categoryTotals;
    }

    public BigDecimal getTotalExpenses() {
        return totalExpenses;
    }

    public String getTopCategory() {
        return topCategory;
    }

    public List<CategoryTotal> getCategoryTotals() {
        return categoryTotals;
    }
}