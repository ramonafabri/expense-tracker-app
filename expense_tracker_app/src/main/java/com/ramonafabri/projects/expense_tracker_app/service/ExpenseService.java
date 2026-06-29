package com.ramonafabri.projects.expense_tracker_app.service;

import com.ramonafabri.projects.expense_tracker_app.exception.ExpenseNotFoundException;
import com.ramonafabri.projects.expense_tracker_app.model.domain.Expense;
import com.ramonafabri.projects.expense_tracker_app.model.domain.ExpenseCategory;
import com.ramonafabri.projects.expense_tracker_app.model.dto.ExpenseCommand;
import com.ramonafabri.projects.expense_tracker_app.repository.ExpenseRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    @Autowired
    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }


    public Expense createExpense(@Valid ExpenseCommand command){
        Expense expense = new Expense();

        expense.setTitle(command.getTitle());
        expense.setAmount(command.getAmount());
        expense.setCategory(command.getCategory());
        if (command.getExpenseDate() != null) {
            expense.setExpenseDate(command.getExpenseDate());
        }
        expense.setNote(command.getNote());

        return expenseRepository.save(expense);
    }

    public List<Expense> listExpenses(){
        return expenseRepository.findAll();
    }

    public Expense findById(Long id){
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ExpenseNotFoundException("Expense not found with this id: " + id));
    }

    public Expense updateExpense(Long id, @Valid ExpenseCommand command){
        Expense expense = findById(id);

        expense.setTitle(command.getTitle());
        expense.setAmount(command.getAmount());
        expense.setCategory(command.getCategory());
        if (command.getExpenseDate() != null) {
            expense.setExpenseDate(command.getExpenseDate());
        }
        expense.setNote(command.getNote());

        return expenseRepository.save(expense);
    }

    public void deleteExpense(Long id){
        Expense expense = findById(id);
        expenseRepository.delete(expense);
    }

    public List<Expense> filterByCategory(ExpenseCategory category){
        return expenseRepository.findByCategory(category);
    }

    public List<Expense> filterByDateRange(LocalDate start, LocalDate end){
        return expenseRepository.findByExpenseDateBetween(start, end);
    }

    public double calculateTotalAmount(){
        double total = 0;

        for (Expense expense : expenseRepository.findAll()) {
            total = total + expense.getAmount();
        }
        return total;
    }

    public double calculateTotalAmountByCategory(ExpenseCategory category){
        double total = 0;

        for (Expense expense : expenseRepository.findByCategory(category)) {
            total = total + expense.getAmount();
        }
        return total;
    }
}
