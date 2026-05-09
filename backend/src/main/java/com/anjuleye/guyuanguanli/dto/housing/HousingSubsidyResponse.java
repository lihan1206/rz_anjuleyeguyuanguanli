package com.anjuleye.guyuanguanli.dto.housing;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record HousingSubsidyResponse(
        Long id,
        Long employeeId,
        String employeeName,
        BigDecimal amount,
        LocalDate month,
        String status,
        String statusLabel,
        String remark,
        LocalDateTime createdAt
) {
}

