package com.anjuleye.guyuanguanli.controller;

import com.anjuleye.guyuanguanli.common.ApiResponse;
import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.contract.ContractRequest;
import com.anjuleye.guyuanguanli.dto.contract.ContractResponse;
import com.anjuleye.guyuanguanli.service.ContractService;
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
@RequestMapping("/api/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @GetMapping
    public ApiResponse<PageResponse<ContractResponse>> page(
            @RequestParam(required = false) Long employeeId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ApiResponse.ok(contractService.page(employeeId, page, size));
    }

    @PostMapping
    public ApiResponse<ContractResponse> create(@RequestBody @Valid ContractRequest request) {
        return ApiResponse.ok("新增成功", contractService.create(request));
    }

    @PutMapping("/{id}")
    public ApiResponse<ContractResponse> update(@PathVariable Long id, @RequestBody @Valid ContractRequest request) {
        return ApiResponse.ok("修改成功", contractService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        contractService.delete(id);
        return ApiResponse.ok("删除成功", null);
    }
}
