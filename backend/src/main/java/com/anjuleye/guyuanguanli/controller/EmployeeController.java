package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.common.IdNameOption;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeDetailResponse;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeRequest;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeResponse;
import com.anjuleye.guyuanguanli.service.EmployeeService;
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

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ApiResponse<PageResponse<EmployeeResponse>> page(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(employeeService.page(keyword, status, page, size));
    }

    @GetMapping("/options")
    public ApiResponse<List<IdNameOption>> options() {
        return ApiResponse.ok(employeeService.listOptions().stream()
                .map(item -> new IdNameOption(item.id(), item.name() + "（" + item.employeeNo() + "）"))
                .toList());
    }

    @GetMapping("/{id}")
    public ApiResponse<EmployeeDetailResponse> detail(@PathVariable Long id) {
        return ApiResponse.ok(employeeService.detail(id));
    }

    @PostMapping
    public ApiResponse<EmployeeResponse> create(@RequestBody @Valid EmployeeRequest request) {
        return ApiResponse.ok("新增成功", employeeService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<EmployeeResponse> update(@PathVariable Long id, @RequestBody @Valid EmployeeRequest request) {
        return ApiResponse.ok("修改成功", employeeService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        employeeService.delete(id);
        return ApiResponse.ok("删除成功", null);
    }
}
