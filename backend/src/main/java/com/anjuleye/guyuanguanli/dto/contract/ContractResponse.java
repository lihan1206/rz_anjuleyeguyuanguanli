package com.anjuleye.guyuanguanli.dto.contract;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ContractResponse(
        Long id,
        Long employeeId,
        String employeeName,
        String contractNo,
        LocalDate startDate,
        LocalDate endDate,
        String status,
        String statusLabel,
        LocalDate signedAt,
        String remark,
        LocalDateTime createdAt
) {
}

