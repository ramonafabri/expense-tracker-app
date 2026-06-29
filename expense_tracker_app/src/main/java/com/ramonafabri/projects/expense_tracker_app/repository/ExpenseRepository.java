package com.ramonafabri.projects.expense_tracker_app.repository;

import com.ramonafabri.projects.expense_tracker_app.model.domain.Expense;
import com.ramonafabri.projects.expense_tracker_app.model.domain.ExpenseCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    Optional<Expense>findByTitle(String title);

    List<Expense> findByCategory(ExpenseCategory category);

    List<Expense> findByExpenseDateBetween(LocalDate start, LocalDate end);

}
