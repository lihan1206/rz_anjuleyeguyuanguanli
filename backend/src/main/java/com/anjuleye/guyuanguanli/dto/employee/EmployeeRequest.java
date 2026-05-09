package com.anjuleye.guyuanguanli.dto.employee;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public record EmployeeRequest(
        @NotBlank(message = "工号不能为空") String employeeNo,
        @NotBlank(message = "姓名不能为空") String name,
        @NotBlank(message = "部门不能为空") String department,
        @NotBlank(message = "岗位不能为空") String position,
        String phone,
        @Email(message = "邮箱格式不正确") String email,
        @NotBlank(message = "状态不能为空") String status,
        LocalDate hireDate,
        String remark
) {
}

