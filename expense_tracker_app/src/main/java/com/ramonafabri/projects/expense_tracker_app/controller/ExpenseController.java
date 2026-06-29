package com.ramonafabri.projects.expense_tracker_app.controller;

import com.ramonafabri.projects.expense_tracker_app.exception.ExpenseNotFoundException;
import com.ramonafabri.projects.expense_tracker_app.model.domain.Expense;
import com.ramonafabri.projects.expense_tracker_app.model.domain.ExpenseCategory;
import com.ramonafabri.projects.expense_tracker_app.model.dto.ExpenseCommand;
import com.ramonafabri.projects.expense_tracker_app.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private ExpenseService expenseService;

    @Autowired
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@Valid @RequestBody ExpenseCommand command){
        Expense expense = expenseService.createExpense(command);
        return new ResponseEntity<>(expense, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Expense>> listExpenses(){
        return new ResponseEntity<>(expenseService.listExpenses(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Expense> findExpenseById(@PathVariable Long id){
        return new ResponseEntity<>(expenseService.findById(id), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long id, @Valid @RequestBody ExpenseCommand command){
        return new ResponseEntity<>(expenseService.updateExpense(id, command), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Expense>> filterByCategory(@PathVariable ExpenseCategory category){
        return new ResponseEntity<>(expenseService.filterByCategory(category), HttpStatus.OK);
    }

    @GetMapping("/date-range")
    public ResponseEntity<List<Expense>> filterByDateRange(@RequestParam LocalDate start, @RequestParam LocalDate end){
        return new ResponseEntity<>(expenseService.filterByDateRange(start, end), HttpStatus.OK);
    }

    @GetMapping("/total")
    public ResponseEntity<Double> calculateTotalAmount(){
        return new ResponseEntity<>(expenseService.calculateTotalAmount(), HttpStatus.OK);
    }

    @GetMapping("/total/category/{category}")
    public ResponseEntity<Double> calculateTotalAmountByCategory(@PathVariable ExpenseCategory category){
        return new ResponseEntity<>(expenseService.calculateTotalAmountByCategory(category), HttpStatus.OK);
    }

    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<String> handleExpenseNotFoundException(ExpenseNotFoundException exception){
        return new ResponseEntity<>(exception.getMessage(), HttpStatus.NOT_FOUND);
    }

}
