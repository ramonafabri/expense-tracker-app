package com.ramonafabri.projects.expense_tracker_app.service;

import com.ramonafabri.projects.expense_tracker_app.exception.ExpenseNotFoundException;
import com.ramonafabri.projects.expense_tracker_app.model.domain.Expense;
import com.ramonafabri.projects.expense_tracker_app.model.domain.ExpenseCategory;
import com.ramonafabri.projects.expense_tracker_app.model.dto.ExpenseCommand;
import com.ramonafabri.projects.expense_tracker_app.repository.ExpenseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class ExpenseServiceTest {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private ExpenseRepository expenseRepository;

    @BeforeEach
    void clearDatabase() {
        expenseRepository.deleteAll();
    }

    @Test
    void createExpense() {
        ExpenseCommand command = new ExpenseCommand("Groceries", 45.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Weekly shopping");

        Expense expense = expenseService.createExpense(command);

        assertEquals("Groceries", expense.getTitle());
        assertEquals(45.5, expense.getAmount());
        assertEquals(ExpenseCategory.FOOD, expense.getCategory());
        assertEquals(1, expenseService.listExpenses().size());
    }

    @Test
    void listExpenses() {
        ExpenseCommand command = new ExpenseCommand("Bus ticket", 3.5, ExpenseCategory.TRANSPORT, LocalDate.of(2026, 6, 29), "Morning ticket");
        expenseService.createExpense(command);

        List<Expense> expenses = expenseService.listExpenses();

        assertEquals(1, expenses.size());
        assertEquals("Bus ticket", expenses.get(0).getTitle());
    }

    @Test
    void findById() {
        ExpenseCommand command = new ExpenseCommand("Medicine", 12.0, ExpenseCategory.HEALTH, LocalDate.of(2026, 6, 29), "Pharmacy");
        Expense createdExpense = expenseService.createExpense(command);

        Expense expense = expenseService.findById(createdExpense.getId());

        assertEquals("Medicine", expense.getTitle());
    }

    @Test
    void findByIdThrowsExceptionWhenExpenseDoesNotExist() {
        assertThrows(ExpenseNotFoundException.class, () -> {
            expenseService.findById(999L);
        });
    }

    @Test
    void updateExpense() {
        ExpenseCommand command = new ExpenseCommand("Coffee", 4.0, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Morning coffee");
        Expense createdExpense = expenseService.createExpense(command);

        ExpenseCommand updateCommand = new ExpenseCommand("Lunch", 10.0, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 30), "Lunch menu");
        Expense updatedExpense = expenseService.updateExpense(createdExpense.getId(), updateCommand);

        assertEquals("Lunch", updatedExpense.getTitle());
        assertEquals(10.0, updatedExpense.getAmount());
        assertEquals(LocalDate.of(2026, 6, 30), updatedExpense.getExpenseDate());
    }

    @Test
    void deleteExpense() {
        ExpenseCommand command = new ExpenseCommand("Cinema", 15.0, ExpenseCategory.ENTERTAINMENT, LocalDate.of(2026, 6, 29), "Movie night");
        Expense createdExpense = expenseService.createExpense(command);

        expenseService.deleteExpense(createdExpense.getId());

        assertTrue(expenseService.listExpenses().isEmpty());
    }

    @Test
    void filterByCategory() {
        expenseService.createExpense(new ExpenseCommand("Groceries", 45.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Weekly shopping"));
        expenseService.createExpense(new ExpenseCommand("Bus ticket", 3.5, ExpenseCategory.TRANSPORT, LocalDate.of(2026, 6, 29), "Morning ticket"));

        List<Expense> expenses = expenseService.filterByCategory(ExpenseCategory.FOOD);

        assertEquals(1, expenses.size());
        assertEquals("Groceries", expenses.get(0).getTitle());
    }

    @Test
    void filterByDateRange() {
        expenseService.createExpense(new ExpenseCommand("Groceries", 45.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 10), "Weekly shopping"));
        expenseService.createExpense(new ExpenseCommand("Rent", 500.0, ExpenseCategory.RENT, LocalDate.of(2026, 7, 1), "Monthly rent"));

        List<Expense> expenses = expenseService.filterByDateRange(LocalDate.of(2026, 6, 1), LocalDate.of(2026, 6, 30));

        assertEquals(1, expenses.size());
        assertEquals("Groceries", expenses.get(0).getTitle());
    }

    @Test
    void calculateTotalAmount() {
        expenseService.createExpense(new ExpenseCommand("Groceries", 45.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Weekly shopping"));
        expenseService.createExpense(new ExpenseCommand("Bus ticket", 3.5, ExpenseCategory.TRANSPORT, LocalDate.of(2026, 6, 29), "Morning ticket"));

        double total = expenseService.calculateTotalAmount();

        assertEquals(49.0, total);
    }

    @Test
    void calculateTotalAmountByCategory() {
        expenseService.createExpense(new ExpenseCommand("Groceries", 45.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Weekly shopping"));
        expenseService.createExpense(new ExpenseCommand("Coffee", 4.5, ExpenseCategory.FOOD, LocalDate.of(2026, 6, 29), "Morning coffee"));
        expenseService.createExpense(new ExpenseCommand("Bus ticket", 3.5, ExpenseCategory.TRANSPORT, LocalDate.of(2026, 6, 29), "Morning ticket"));

        double total = expenseService.calculateTotalAmountByCategory(ExpenseCategory.FOOD);

        assertEquals(50.0, total);
    }
}
