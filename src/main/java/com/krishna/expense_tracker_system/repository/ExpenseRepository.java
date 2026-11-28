package com.krishna.expense_tracker_system.repository;

import com.krishna.expense_tracker_system.dto.CategoryTotal;
import com.krishna.expense_tracker_system.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserIdOrderByExpenseDateDesc(Long userId);

    Optional<Expense> findByIdAndUserId(Long id, Long userId);

    void deleteByUserId(Long userId);

    @Query("SELECT e FROM Expense e JOIN FETCH e.user ORDER BY e.expenseDate DESC")
    List<Expense> findAllWithUser();
}
