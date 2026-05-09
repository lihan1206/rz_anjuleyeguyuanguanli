package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.contract.ContractRequest;
import com.anjuleye.guyuanguanli.dto.contract.ContractResponse;
import com.anjuleye.guyuanguanli.entity.Contract;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.enums.ContractStatus;
import com.anjuleye.guyuanguanli.exception.BusinessException;
import com.anjuleye.guyuanguanli.exception.NotFoundException;
import com.anjuleye.guyuanguanli.repository.ContractRepository;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final ContractRepository contractRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public PageResponse<ContractResponse> page(Long employeeId, int page, int size) {
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Page<Contract> result = employeeId == null ? contractRepository.findAll(pageable) : contractRepository.findByEmployee_Id(employeeId, pageable);
        return new PageResponse<>(result.map(this::toResponse).getContent(), result.getTotalElements(), page, size);
    }

    @Transactional
    public ContractResponse create(ContractRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        if (request.endDate().isBefore(request.startDate())) {
            throw new BusinessException("结束日期不能早于开始日期");
        }
        Contract contract = Contract.builder()
                .employee(employee)
                .contractNo(request.contractNo())
                .startDate(request.startDate())
                .endDate(request.endDate())
                .status(ContractStatus.valueOf(request.status()))
                .signedAt(request.signedAt())
                .remark(request.remark())
                .build();
        return toResponse(contractRepository.save(contract));
    }

    @Transactional
    public ContractResponse update(Long id, ContractRequest request) {
        Contract contract = contractRepository.findById(id).orElseThrow(() -> new NotFoundException("合同不存在"));
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        if (request.endDate().isBefore(request.startDate())) {
            throw new BusinessException("结束日期不能早于开始日期");
        }
        contract.setEmployee(employee);
        contract.setContractNo(request.contractNo());
        contract.setStartDate(request.startDate());
        contract.setEndDate(request.endDate());
        contract.setStatus(ContractStatus.valueOf(request.status()));
        contract.setSignedAt(request.signedAt());
        contract.setRemark(request.remark());
        return toResponse(contractRepository.save(contract));
    }

    @Transactional
    public void delete(Long id) {
        if (!contractRepository.existsById(id)) {
            throw new NotFoundException("合同不存在");
        }
        contractRepository.deleteById(id);
    }

    private ContractResponse toResponse(Contract contract) {
        return new ContractResponse(
                contract.getId(),
                contract.getEmployee().getId(),
                contract.getEmployee().getName(),
                contract.getContractNo(),
                contract.getStartDate(),
                contract.getEndDate(),
                contract.getStatus().name(),
                contract.getStatus().getLabel(),
                contract.getSignedAt(),
                contract.getRemark(),
                contract.getCreatedAt()
        );
    }
}
