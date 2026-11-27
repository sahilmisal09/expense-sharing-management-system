package com.splitwise.splitwise.dtos;

import java.math.BigDecimal;

public record GroupSummaryResponse(
    String groupId,
    String groupName,
    String groupDescription,
    BigDecimal totalBalance,
    String balanceType
) {}