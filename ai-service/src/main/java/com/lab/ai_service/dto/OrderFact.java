package com.lab.ai_service.dto;

import java.math.BigDecimal;

public record OrderFact(
        Long id,
        String productName,
        Integer quantity,
        BigDecimal totalAmount,
        String customerId
) {}