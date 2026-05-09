package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.attendance.AttendanceRequest;
import com.anjuleye.guyuanguanli.dto.attendance.AttendanceResponse;
import com.anjuleye.guyuanguanli.service.AttendanceService;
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
@RequestMapping("/api/attendances")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @GetMapping
    public ApiResponse<PageResponse<AttendanceResponse>> page(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(attendanceService.page(employeeId, page, size));
    }

    @PostMapping
    public ApiResponse<AttendanceResponse> create(@RequestBody @Valid AttendanceRequest request) {
        return ApiResponse.ok("新增成功", attendanceService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<AttendanceResponse> update(@PathVariable Long id, @RequestBody @Valid AttendanceRequest request) {
        return ApiResponse.ok("修改成功", attendanceService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        attendanceService.delete(id);
        return ApiResponse.ok("删除成功", null);
    }
}
