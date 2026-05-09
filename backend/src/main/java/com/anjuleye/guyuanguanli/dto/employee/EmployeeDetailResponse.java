package com.anjuleye.guyuanguanli.dto.employee;

import com.anjuleye.guyuanguanli.dto.attendance.AttendanceResponse;
import com.anjuleye.guyuanguanli.dto.contract.ContractResponse;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyResponse;
import com.anjuleye.guyuanguanli.dto.salary.SalaryResponse;

import java.util.List;

public record EmployeeDetailResponse(
        EmployeeResponse employee,
        List<ContractResponse> contracts,
        List<SalaryResponse> salaries,
        List<AttendanceResponse> attendances,
        List<HousingSubsidyResponse> subsidies
) {
}

