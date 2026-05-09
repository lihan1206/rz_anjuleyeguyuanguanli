package com.anjuleye.guyuanguanli.dto.housing;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record HousingSubsidyRequest(
        @NotNull(message = "员工不能为空") Long employeeId,
        @NotNull(message = "金额不能为空") BigDecimal amount,
        @NotNull(message = "月份不能为空") LocalDate month,
        @NotBlank(message = "状态不能为空") String status,
        String remark
) {
}

