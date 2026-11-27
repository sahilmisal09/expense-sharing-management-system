package com.splitwise.splitwise.services;

import com.splitwise.splitwise.dtos.CreateExpenseRequest;
import com.splitwise.splitwise.dtos.CreateExpenseResponse;
import com.splitwise.splitwise.entites.Expense;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

public interface ExpenseService {
    Expense createExpense(String userId, String groupId,@Valid CreateExpenseRequest createExpenseRequest);
}
