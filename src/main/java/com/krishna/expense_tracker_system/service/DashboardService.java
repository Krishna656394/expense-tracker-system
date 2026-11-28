package com.krishna.expense_tracker_system.service;

import com.krishna.expense_tracker_system.dto.DashboardResponse;
import com.krishna.expense_tracker_system.entity.User;
import com.krishna.expense_tracker_system.exception.UnauthorizedException;
import com.krishna.expense_tracker_system.repository.DashboardRepository;
import com.krishna.expense_tracker_system.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class DashboardService {
    private final DashboardRepository dashboardRepository;
    private final UserRepository userRepository;

    public DashboardService(DashboardRepository dashboardRepository, UserRepository userRepository) {
        this.dashboardRepository = dashboardRepository;
        this.userRepository = userRepository;
    }

    public DashboardResponse getDashboard(Long userId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UnauthorizedException("User Not Exist"));

        LocalDate today = LocalDate.now();
        LocalDate start = today.withDayOfMonth(1);
        LocalDate end = today.withDayOfMonth(today.lengthOfMonth());

        BigDecimal total = dashboardRepository.getTotalByUserId(userId);
        BigDecimal thisMonth = dashboardRepository.getTotalBetweenDates(userId, start, end);

        BigDecimal budget = user.getMonthlyBudget();
        if (budget == null) {
            budget = BigDecimal.ZERO;
        }

        BigDecimal remaining = budget.subtract(thisMonth);

        return new DashboardResponse(total, thisMonth, budget, remaining);
    }
}
