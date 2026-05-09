package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.attendance.AttendanceResponse;
import com.anjuleye.guyuanguanli.dto.contract.ContractResponse;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeDetailResponse;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeRequest;
import com.anjuleye.guyuanguanli.dto.employee.EmployeeResponse;
import com.anjuleye.guyuanguanli.dto.housing.HousingSubsidyResponse;
import com.anjuleye.guyuanguanli.dto.salary.SalaryResponse;
import com.anjuleye.guyuanguanli.entity.Attendance;
import com.anjuleye.guyuanguanli.entity.Contract;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.HousingSubsidy;
import com.anjuleye.guyuanguanli.entity.Salary;
import com.anjuleye.guyuanguanli.entity.enums.EmployeeStatus;
import com.anjuleye.guyuanguanli.exception.BusinessException;
import com.anjuleye.guyuanguanli.exception.NotFoundException;
import com.anjuleye.guyuanguanli.repository.AttendanceRepository;
import com.anjuleye.guyuanguanli.repository.ContractRepository;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import com.anjuleye.guyuanguanli.repository.HousingSubsidyRepository;
import com.anjuleye.guyuanguanli.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final ContractRepository contractRepository;
    private final SalaryRepository salaryRepository;
    private final AttendanceRepository attendanceRepository;
    private final HousingSubsidyRepository housingSubsidyRepository;

    public PageResponse<EmployeeResponse> page(String keyword, String status, int page, int size) {
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size, Sort.by(Sort.Direction.DESC, "createdAt"));
        Specification<Employee> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (keyword != null && !keyword.isBlank()) {
                String like = "%" + keyword.trim() + "%";
                predicates.add(cb.or(
                        cb.like(root.get("name"), like),
                        cb.like(root.get("employeeNo"), like),
                        cb.like(root.get("department"), like),
                        cb.like(root.get("position"), like)
                ));
            }
            if (status != null && !status.isBlank()) {
                predicates.add(cb.equal(root.get("status"), EmployeeStatus.valueOf(status)));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        Page<Employee> result = employeeRepository.findAll(spec, pageable);
        return new PageResponse<>(result.map(this::toResponse).getContent(), result.getTotalElements(), page, size);
    }

    public List<EmployeeResponse> listOptions() {
        return employeeRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
                .stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public EmployeeDetailResponse detail(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("员工不存在"));
        return new EmployeeDetailResponse(
                toResponse(employee),
                contractRepository.findByEmployee_IdOrderByStartDateDesc(id).stream().map(this::toContractResponse).toList(),
                salaryRepository.findByEmployee_IdOrderByPayMonthDesc(id).stream().map(this::toSalaryResponse).toList(),
                attendanceRepository.findByEmployee_IdOrderByAttendDateDesc(id).stream().map(this::toAttendanceResponse).toList(),
                housingSubsidyRepository.findByEmployee_IdOrderByMonthDesc(id).stream().map(this::toHousingResponse).toList()
        );
    }

    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        employeeRepository.findByEmployeeNo(request.employeeNo())
                .ifPresent(employee -> {
                    throw new BusinessException("工号已存在");
                });
        Employee employee = Employee.builder()
                .employeeNo(request.employeeNo())
                .name(request.name())
                .department(request.department())
                .position(request.position())
                .phone(request.phone())
                .email(request.email())
                .status(EmployeeStatus.valueOf(request.status()))
                .hireDate(request.hireDate())
                .remark(request.remark())
                .build();
        return toResponse(employeeRepository.save(employee));
    }

    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("员工不存在"));
        employeeRepository.findByEmployeeNo(request.employeeNo())
                .filter(exist -> !exist.getId().equals(id))
                .ifPresent(exist -> {
                    throw new BusinessException("工号已存在");
                });
        employee.setEmployeeNo(request.employeeNo());
        employee.setName(request.name());
        employee.setDepartment(request.department());
        employee.setPosition(request.position());
        employee.setPhone(request.phone());
        employee.setEmail(request.email());
        employee.setStatus(EmployeeStatus.valueOf(request.status()));
        employee.setHireDate(request.hireDate());
        employee.setRemark(request.remark());
        return toResponse(employeeRepository.save(employee));
    }

    @Transactional
    public void delete(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new NotFoundException("员工不存在");
        }
        employeeRepository.deleteById(id);
    }

    private EmployeeResponse toResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getEmployeeNo(),
                employee.getName(),
                employee.getDepartment(),
                employee.getPosition(),
                employee.getPhone(),
                employee.getEmail(),
                employee.getStatus().name(),
                employee.getStatus().getLabel(),
                employee.getHireDate(),
                employee.getRemark(),
                employee.getCreatedAt()
        );
    }

    private ContractResponse toContractResponse(Contract contract) {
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

    private SalaryResponse toSalaryResponse(Salary salary) {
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

    private AttendanceResponse toAttendanceResponse(Attendance attendance) {
        return new AttendanceResponse(
                attendance.getId(),
                attendance.getEmployee().getId(),
                attendance.getEmployee().getName(),
                attendance.getAttendDate(),
                attendance.getStatus().name(),
                attendance.getStatus().getLabel(),
                attendance.getSource(),
                attendance.getRemark(),
                attendance.getCreatedAt()
        );
    }

    private HousingSubsidyResponse toHousingResponse(HousingSubsidy housingSubsidy) {
        return new HousingSubsidyResponse(
                housingSubsidy.getId(),
                housingSubsidy.getEmployee().getId(),
                housingSubsidy.getEmployee().getName(),
                housingSubsidy.getAmount(),
                housingSubsidy.getMonth(),
                housingSubsidy.getStatus().name(),
                housingSubsidy.getStatus().getLabel(),
                housingSubsidy.getRemark(),
                housingSubsidy.getCreatedAt()
        );
    }
}

