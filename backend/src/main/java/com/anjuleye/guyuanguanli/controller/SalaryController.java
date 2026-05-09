package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.salary.SalaryRequest;
import com.anjuleye.guyuanguanli.dto.salary.SalaryResponse;
import com.anjuleye.guyuanguanli.service.SalaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    @GetMapping
    public ApiResponse<PageResponse<SalaryResponse>> page(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(salaryService.page(employeeId, page, size));
    }

    @PostMapping
    public ApiResponse<SalaryResponse> create(@RequestBody @Valid SalaryRequest request) {
        return ApiResponse.ok("新增成功", salaryService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<SalaryResponse> update(@PathVariable Long id, @RequestBody @Valid SalaryRequest request) {
        return ApiResponse.ok("修改成功", salaryService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        salaryService.delete(id);
        return ApiResponse.ok("删除成功", null);
    }
}
