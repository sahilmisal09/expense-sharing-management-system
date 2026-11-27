package com.splitwise.splitwise.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record AddMembersRequest(
        @NotEmpty
        List<@NotBlank String> userEmails
) {
}
