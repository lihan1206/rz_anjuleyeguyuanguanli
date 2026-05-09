package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.LabelValue;
import com.anjuleye.guyuanguanli.common.MonthValue;
import com.anjuleye.guyuanguanli.dto.report.SummaryResponse;
import com.anjuleye.guyuanguanli.entity.Attendance;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.Salary;
import com.anjuleye.guyuanguanli.entity.enums.AttendanceStatus;
import com.anjuleye.guyuanguanli.entity.enums.ContractStatus;
import com.anjuleye.guyuanguanli.entity.enums.EmployeeStatus;
import com.anjuleye.guyuanguanli.entity.enums.HousingSubsidyStatus;
import com.anjuleye.guyuanguanli.repository.AttendanceRepository;
import com.anjuleye.guyuanguanli.repository.ContractRepository;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import com.anjuleye.guyuanguanli.repository.HousingSubsidyRepository;
import com.anjuleye.guyuanguanli.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final EmployeeRepository employeeRepository;
    private final ContractRepository contractRepository;
    private final SalaryRepository salaryRepository;
    private final AttendanceRepository attendanceRepository;
    private final HousingSubsidyRepository housingSubsidyRepository;

    public SummaryResponse summary() {
        List<Employee> employees = employeeRepository.findAll();
        List<Attendance> attendances = attendanceRepository.findAll();
        List<Salary> salaries = salaryRepository.findAll();

        long employeeCount = employees.size();
        long activeCount = employeeRepository.countByStatus(EmployeeStatus.ACTIVE);
        long expiringContracts = contractRepository.countByEndDateBetween(LocalDate.now(), LocalDate.now().plusDays(30));
        long housingPendingCount = housingSubsidyRepository.countByStatus(HousingSubsidyStatus.PENDING);

        long presentCount = attendanceRepository.countByStatus(AttendanceStatus.PRESENT);
        long attendanceCount = attendanceRepository.countByAttendDateBetween(LocalDate.now().minusMonths(1), LocalDate.now());

        BigDecimal totalSalaryAmount = salaries.stream()
                .map(Salary::getTotalSalary)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Long> deptMap = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
        List<LabelValue> deptDistribution = deptMap.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(item -> new LabelValue(item.getKey(), BigDecimal.valueOf(item.getValue())))
                .toList();

        Map<AttendanceStatus, Long> attMap = attendances.stream()
                .collect(Collectors.groupingBy(Attendance::getStatus, Collectors.counting()));
        List<LabelValue> attendanceDistribution = attMap.entrySet().stream()
                .map(item -> new LabelValue(item.getKey().getLabel(), BigDecimal.valueOf(item.getValue())))
                .toList();

        List<MonthValue> salaryTrend = buildSalaryTrend();

        return new SummaryResponse(
                employeeCount,
                activeCount,
                expiringContracts,
                presentCount,
                attendanceCount,
                housingPendingCount,
                totalSalaryAmount,
                deptDistribution,
                attendanceDistribution,
                salaryTrend
        );
    }

    private List<MonthValue> buildSalaryTrend() {
        YearMonth now = YearMonth.now();
        List<YearMonth> months = List.of(
                now.minusMonths(5),
                now.minusMonths(4),
                now.minusMonths(3),
                now.minusMonths(2),
                now.minusMonths(1),
                now
        );
        return months.stream().map(month -> {
            BigDecimal total = salaryRepository.findByPayMonthBetween(month.atDay(1), month.atEndOfMonth())
                    .stream()
                    .map(Salary::getTotalSalary)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            return new MonthValue(month.toString(), total);
        }).toList();
    }
}
