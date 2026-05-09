package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyRequest;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyResponse;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.HousingSubsidy;
import com.anjuleye.guyuanguanli.entity.enums.HousingSubsidyStatus;
import com.anjuleye.guyuanguanli.exception.NotFoundException;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import com.anjuleye.guyuanguanli.repository.HousingSubsidyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HousingSubsidyService {

    private final HousingSubsidyRepository housingSubsidyRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public PageResponse<HousingSubsidyResponse> page(Long employeeId, int page, int size) {
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size, Sort.by(Sort.Direction.DESC, "month"));
        Page<HousingSubsidy> result = employeeId == null ? housingSubsidyRepository.findAll(pageable) : housingSubsidyRepository.findByEmployee_Id(employeeId, pageable);
        return new PageResponse<>(result.map(this::toResponse).getContent(), result.getTotalElements(), page, size);
    }

    @Transactional
    public HousingSubsidyResponse create(HousingSubsidyRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        HousingSubsidy subsidy = HousingSubsidy.builder()
                .employee(employee)
                .amount(request.amount())
                .month(request.month())
                .status(HousingSubsidyStatus.valueOf(request.status()))
                .remark(request.remark())
                .build();
        return toResponse(housingSubsidyRepository.save(subsidy));
    }

    @Transactional
    public HousingSubsidyResponse update(Long id, HousingSubsidyRequest request) {
        HousingSubsidy subsidy = housingSubsidyRepository.findById(id).orElseThrow(() -> new NotFoundException("住房补贴记录不存在"));
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        subsidy.setEmployee(employee);
        subsidy.setAmount(request.amount());
        subsidy.setMonth(request.month());
        subsidy.setStatus(HousingSubsidyStatus.valueOf(request.status()));
        subsidy.setRemark(request.remark());
        return toResponse(housingSubsidyRepository.save(subsidy));
    }

    @Transactional
    public void delete(Long id) {
        if (!housingSubsidyRepository.existsById(id)) {
            throw new NotFoundException("住房补贴记录不存在");
        }
        housingSubsidyRepository.deleteById(id);
    }

    private HousingSubsidyResponse toResponse(HousingSubsidy subsidy) {
        return new HousingSubsidyResponse(
                subsidy.getId(),
                subsidy.getEmployee().getId(),
                subsidy.getEmployee().getName(),
                subsidy.getAmount(),
                subsidy.getMonth(),
                subsidy.getStatus().name(),
                subsidy.getStatus().getLabel(),
                subsidy.getRemark(),
                subsidy.getCreatedAt()
        );
    }
}
