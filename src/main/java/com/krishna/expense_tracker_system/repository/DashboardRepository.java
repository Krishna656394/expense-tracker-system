package com.krishna.expense_tracker_system.repository;

import com.krishna.expense_tracker_system.dto.CategoryTotal;
import com.krishna.expense_tracker_system.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface DashboardRepository extends JpaRepository<Expense, Long> {

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e WHERE e.user.id = :userId")
    BigDecimal getTotalByUserId(@Param("userId") Long userId);

    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e " +
            "WHERE e.user.id = :userId AND e.expenseDate BETWEEN :start AND :end")
    BigDecimal getTotalBetweenDates(@Param("userId") Long userId,
                                    @Param("start") LocalDate start,
                                    @Param("end") LocalDate end);


    @Query("SELECT new com.krishna.expense_tracker_system.dto.CategoryTotal(e.category, SUM(e.amount)) " +
            "FROM Expense e WHERE e.user.id = :userId " +
            "GROUP BY e.category ORDER BY SUM(e.amount) DESC")
    List<CategoryTotal> getCategoryTotals(@Param("userId") Long userId);
}
