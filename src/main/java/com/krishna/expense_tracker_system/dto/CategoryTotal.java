package com.krishna.expense_tracker_system.dto;

import java.math.BigDecimal;

public class CategoryTotal {

    private final String category;
    private final BigDecimal total;

    public CategoryTotal(String category, BigDecimal total) {
        this.category = category;
        this.total = total;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
