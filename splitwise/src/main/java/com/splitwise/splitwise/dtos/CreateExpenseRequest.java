package com.splitwise.splitwise.dtos;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.math.BigInteger;

public record CreateExpenseRequest(
        @NotBlank
        String description,
        @NotNull
        @Min(value = 1)
        @Positive
        BigDecimal amountInRupee
) {
}
