package com.anjuleye.guyuanguanli.dto.salary;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record SalaryResponse(
        Long id,
        Long employeeId,
        String employeeName,
        BigDecimal baseSalary,
        BigDecimal allowance,
        BigDecimal bonus,
        BigDecimal deduction,
        BigDecimal totalSalary,
        LocalDate payMonth,
        String remark,
        LocalDateTime createdAt
) {
}

