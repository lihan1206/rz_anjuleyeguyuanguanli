package com.anjuleye.guyuanguanli.dto.report;

import com.anjuleye.guyuanguanli.common.LabelValue;
import com.anjuleye.guyuanguanli.common.MonthValue;

import java.math.BigDecimal;
import java.util.List;

public record SummaryResponse(
        long employeeCount,
        long activeEmployeeCount,
        long expiringContractCount,
        long presentCount,
        long attendanceCount,
        long housingPendingCount,
        BigDecimal totalSalaryAmount,
        List<LabelValue> departmentDistribution,
        List<LabelValue> attendanceDistribution,
        List<MonthValue> salaryTrend
) {
}

