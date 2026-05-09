package com.anjuleye.guyuanguanli.dto.contract;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ContractRequest(
        @NotNull(message = "员工不能为空") Long employeeId,
        @NotBlank(message = "合同编号不能为空") String contractNo,
        @NotNull(message = "开始日期不能为空") LocalDate startDate,
        @NotNull(message = "结束日期不能为空") LocalDate endDate,
        @NotBlank(message = "状态不能为空") String status,
        LocalDate signedAt,
        String remark
) {
}

