package com.ramonafabri.projects.expense_tracker_app.model.dto;

import com.ramonafabri.projects.expense_tracker_app.model.domain.ExpenseCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class ExpenseCommand {

    @NotBlank(message = "Title cannot be empty")
    private  String title;

    @NotNull(message = "Amount cannot be empty")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    @NotNull(message = "Category cannot be empty")
    private ExpenseCategory category;

    private LocalDate expenseDate;

    private String note;

    public ExpenseCommand() {
    }

    public ExpenseCommand(String title, Double amount, ExpenseCategory category, LocalDate expenseDate, String note) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
        this.note = note;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public void setCategory(ExpenseCategory category) {
        this.category = category;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public void setExpenseDate(LocalDate expenseDate) {
        this.expenseDate = expenseDate;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
