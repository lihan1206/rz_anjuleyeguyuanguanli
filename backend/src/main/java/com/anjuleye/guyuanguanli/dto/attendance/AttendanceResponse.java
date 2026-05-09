package com.anjuleye.guyuanguanli.dto.attendance;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record AttendanceResponse(
        Long id,
        Long employeeId,
        String employeeName,
        LocalDate attendDate,
        String status,
        String statusLabel,
        String source,
        String remark,
        LocalDateTime createdAt
) {
}

