package com.anjuleye.guyuanguanli.dto.attendance;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AttendanceRequest(
        @NotNull(message = "员工不能为空") Long employeeId,
        @NotNull(message = "考勤日期不能为空") LocalDate attendDate,
        @NotBlank(message = "状态不能为空") String status,
        String source,
        String remark
) {
}

