package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyRequest;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyResponse;
import com.anjuleye.guyuanguanli.service.HousingSubsidyService;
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
@RequestMapping("/api/housing-subsidies")
@RequiredArgsConstructor
public class HousingSubsidyController {

    private final HousingSubsidyService housingSubsidyService;

    @GetMapping
    public ApiResponse<PageResponse<HousingSubsidyResponse>> page(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(housingSubsidyService.page(employeeId, page, size));
    }

    @PostMapping
    public ApiResponse<HousingSubsidyResponse> create(@RequestBody @Valid HousingSubsidyRequest request) {
        return ApiResponse.ok("新增成功", housingSubsidyService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<HousingSubsidyResponse> update(@PathVariable Long id, @RequestBody @Valid HousingSubsidyRequest request) {
        return ApiResponse.ok("修改成功", housingSubsidyService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        housingSubsidyService.delete(id);
        return ApiResponse.ok("删除成功", null);
    }
}
