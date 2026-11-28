package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.CategoryTotal;
import com.krishna.expense_tracker_system.dto.ReportResponse;
import com.krishna.expense_tracker_system.repository.DashboardRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ReportService {

    private final DashboardRepository dashboardRepository;

    public ReportService(DashboardRepository dashboardRepository) {
        this.dashboardRepository = dashboardRepository;
    }

    public ReportResponse getReport(Long userId) {

        // 1. Total of all expenses
        BigDecimal total = dashboardRepository.getTotalByUserId(userId);

        // 2. Category-wise totals (biggest first)
        List<CategoryTotal> categoryTotals = dashboardRepository.getCategoryTotals(userId);

        // 3. Top category is the first item, or null if there are no expenses
        String topCategory = null;
        if (!categoryTotals.isEmpty()) {
            topCategory = categoryTotals.get(0).getCategory();
        }

        // 4. Build the response
        return new ReportResponse(total, topCategory, categoryTotals);
    }
}