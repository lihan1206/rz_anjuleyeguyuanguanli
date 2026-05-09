package com.anjuleye.guyuanguanli.dto.employee;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record EmployeeResponse(
        Long id,
        String employeeNo,
        String name,
        String department,
        String position,
        String phone,
        String email,
        String status,
        String statusLabel,
        LocalDate hireDate,
        String remark,
        LocalDateTime createdAt
) {
}

