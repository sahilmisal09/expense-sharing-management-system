package com.splitwise.splitwise.controllers;

import com.splitwise.splitwise.dtos.CreateExpenseRequest;
import com.splitwise.splitwise.dtos.CreateExpenseResponse;
import com.splitwise.splitwise.entites.Expense;
import com.splitwise.splitwise.payloads.ApiResponse;
import com.splitwise.splitwise.services.ExpenseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/expenses")
public class ExpenseController{
    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }


    @PostMapping("/{groupId}/create")
    public ResponseEntity<ApiResponse<CreateExpenseResponse>>createExpense(
            @RequestHeader("X-User-Id") String UserId,
            @RequestBody @Valid CreateExpenseRequest createExpenseRequest,
            @PathVariable String groupId
            ){
        final Expense expense = expenseService.createExpense(UserId,groupId,createExpenseRequest);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.
                success("Expense Created",new CreateExpenseResponse(expense.getId(),expense.getDescription(),expense.getAmount())));
    }
}
