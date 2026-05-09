package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.salary.SalaryRequest;
import com.anjuleye.guyuanguanli.dto.salary.SalaryResponse;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.Salary;
import com.anjuleye.guyuanguanli.exception.NotFoundException;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import com.anjuleye.guyuanguanli.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public PageResponse<SalaryResponse> page(Long employeeId, int page, int size) {
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size, Sort.by(Sort.Direction.DESC, "payMonth"));
        Page<Salary> result = employeeId == null ? salaryRepository.findAll(pageable) : salaryRepository.findByEmployee_Id(employeeId, pageable);
        return new PageResponse<>(result.map(this::toResponse).getContent(), result.getTotalElements(), page, size);
    }

    @Transactional
    public SalaryResponse create(SalaryRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        Salary salary = Salary.builder()
                .employee(employee)
                .baseSalary(request.baseSalary())
                .allowance(request.allowance())
                .bonus(request.bonus())
                .deduction(request.deduction())
                .totalSalary(calcTotal(request.baseSalary(), request.allowance(), request.bonus(), request.deduction()))
                .payMonth(request.payMonth())
                .remark(request.remark())
                .build();
        return toResponse(salaryRepository.save(salary));
    }

    @Transactional
    public SalaryResponse update(Long id, SalaryRequest request) {
        Salary salary = salaryRepository.findById(id).orElseThrow(() -> new NotFoundException("薪资记录不存在"));
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        salary.setEmployee(employee);
        salary.setBaseSalary(request.baseSalary());
        salary.setAllowance(request.allowance());
        salary.setBonus(request.bonus());
        salary.setDeduction(request.deduction());
        salary.setTotalSalary(calcTotal(request.baseSalary(), request.allowance(), request.bonus(), request.deduction()));
        salary.setPayMonth(request.payMonth());
        salary.setRemark(request.remark());
        return toResponse(salaryRepository.save(salary));
    }

    @Transactional
    public void delete(Long id) {
        if (!salaryRepository.existsById(id)) {
            throw new NotFoundException("薪资记录不存在");
        }
        salaryRepository.deleteById(id);
    }

    private BigDecimal calcTotal(BigDecimal baseSalary, BigDecimal allowance, BigDecimal bonus, BigDecimal deduction) {
        return baseSalary.add(allowance).add(bonus).subtract(deduction);
    }

    private SalaryResponse toResponse(Salary salary) {
        return new SalaryResponse(
                salary.getId(),
                salary.getEmployee().getId(),
                salary.getEmployee().getName(),
                salary.getBaseSalary(),
                salary.getAllowance(),
                salary.getBonus(),
                salary.getDeduction(),
                salary.getTotalSalary(),
                salary.getPayMonth(),
                salary.getRemark(),
                salary.getCreatedAt()
        );
    }
}
