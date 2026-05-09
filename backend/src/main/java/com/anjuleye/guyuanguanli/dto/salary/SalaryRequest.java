package com.anjuleye.guyuanguanli.dto.salary;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record SalaryRequest(
        @NotNull(message = "员工不能为空") Long employeeId,
        @NotNull(message = "基础工资不能为空") BigDecimal baseSalary,
        @NotNull(message = "补贴不能为空") BigDecimal allowance,
        @NotNull(message = "奖金不能为空") BigDecimal bonus,
        @NotNull(message = "扣款不能为空") BigDecimal deduction,
        @NotNull(message = "发薪月份不能为空") LocalDate payMonth,
        String remark
) {
}

