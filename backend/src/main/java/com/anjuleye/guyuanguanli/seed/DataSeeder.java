package com.anjuleye.guyuanguanli.seed;

import com.anjuleye.guyuanguanli.entity.Attendance;
import com.anjuleye.guyuanguanli.entity.Contract;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.HousingSubsidy;
import com.anjuleye.guyuanguanli.entity.Salary;
import com.anjuleye.guyuanguanli.entity.User;
import com.anjuleye.guyuanguanli.entity.enums.AttendanceStatus;
import com.anjuleye.guyuanguanli.entity.enums.ContractStatus;
import com.anjuleye.guyuanguanli.entity.enums.EmployeeStatus;
import com.anjuleye.guyuanguanli.entity.enums.HousingSubsidyStatus;
import com.anjuleye.guyuanguanli.entity.enums.UserRole;
import com.anjuleye.guyuanguanli.repository.AttendanceRepository;
import com.anjuleye.guyuanguanli.repository.ContractRepository;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import com.anjuleye.guyuanguanli.repository.HousingSubsidyRepository;
import com.anjuleye.guyuanguanli.repository.SalaryRepository;
import com.anjuleye.guyuanguanli.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    @Bean
    CommandLineRunner initData(UserRepository userRepository,
                               EmployeeRepository employeeRepository,
                               ContractRepository contractRepository,
                               SalaryRepository salaryRepository,
                               AttendanceRepository attendanceRepository,
                               HousingSubsidyRepository housingSubsidyRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            seedUsers(userRepository, passwordEncoder);
            if (employeeRepository.count() == 0) {
                List<Employee> employees = employeeRepository.saveAll(List.of(
                        Employee.builder().employeeNo("YG0001").name("张敏").department("人事部").position("主管").phone("13800000001").email("zhangmin@example.com").status(EmployeeStatus.ACTIVE).hireDate(LocalDate.now().minusYears(3)).remark("负责招聘与制度").build(),
                        Employee.builder().employeeNo("YG0002").name("李强").department("财务部").position("会计").phone("13800000002").email("liqiang@example.com").status(EmployeeStatus.ACTIVE).hireDate(LocalDate.now().minusYears(2)).remark("薪资核算").build(),
                        Employee.builder().employeeNo("YG0003").name("王娜").department("运营部").position("专员").phone("13800000003").email("wangna@example.com").status(EmployeeStatus.PROBATION).hireDate(LocalDate.now().minusMonths(2)).remark("试用期员工").build(),
                        Employee.builder().employeeNo("YG0004").name("赵磊").department("行政部").position("行政主管").phone("13800000004").email("zhaolei@example.com").status(EmployeeStatus.ACTIVE).hireDate(LocalDate.now().minusYears(4)).remark("后勤管理").build(),
                        Employee.builder().employeeNo("YG0005").name("陈晨").department("运营部").position("客服").phone("13800000005").email("chenchen@example.com").status(EmployeeStatus.LEAVE).hireDate(LocalDate.now().minusYears(1)).remark("已离职").build()
                ));
                Contract c1 = Contract.builder().employee(employees.get(0)).contractNo("HT20260001").startDate(LocalDate.now().minusYears(1)).endDate(LocalDate.now().plusMonths(11)).status(ContractStatus.ACTIVE).signedAt(LocalDate.now().minusYears(1)).remark("续签在即").build();
                Contract c2 = Contract.builder().employee(employees.get(1)).contractNo("HT20250002").startDate(LocalDate.now().minusYears(2)).endDate(LocalDate.now().minusMonths(1)).status(ContractStatus.EXPIRED).signedAt(LocalDate.now().minusYears(2)).remark("已到期").build();
                contractRepository.saveAll(List.of(c1, c2));

                salaryRepository.saveAll(List.of(
                        Salary.builder().employee(employees.get(0)).baseSalary(new BigDecimal("7800")).allowance(new BigDecimal("1200")).bonus(new BigDecimal("500")).deduction(new BigDecimal("300")).totalSalary(new BigDecimal("9200")).payMonth(YearMonth.now().minusMonths(1).atDay(1)).remark("正常发放").build(),
                        Salary.builder().employee(employees.get(1)).baseSalary(new BigDecimal("8800")).allowance(new BigDecimal("900")).bonus(new BigDecimal("700")).deduction(new BigDecimal("200")).totalSalary(new BigDecimal("10200")).payMonth(YearMonth.now().atDay(1)).remark("绩效奖金").build(),
                        Salary.builder().employee(employees.get(3)).baseSalary(new BigDecimal("9500")).allowance(new BigDecimal("1500")).bonus(new BigDecimal("800")).deduction(new BigDecimal("350")).totalSalary(new BigDecimal("11450")).payMonth(YearMonth.now().minusMonths(2).atDay(1)).remark("含管理补贴").build()
                ));

                attendanceRepository.saveAll(List.of(
                        Attendance.builder().employee(employees.get(0)).attendDate(LocalDate.now().minusDays(2)).status(AttendanceStatus.PRESENT).source("手动录入").remark("正常").build(),
                        Attendance.builder().employee(employees.get(0)).attendDate(LocalDate.now().minusDays(1)).status(AttendanceStatus.PRESENT).source("手动录入").remark("正常").build(),
                        Attendance.builder().employee(employees.get(1)).attendDate(LocalDate.now().minusDays(2)).status(AttendanceStatus.LEAVE).source("手动录入").remark("事假").build(),
                        Attendance.builder().employee(employees.get(2)).attendDate(LocalDate.now().minusDays(1)).status(AttendanceStatus.PRESENT).source("手动录入").remark("试用期考勤").build(),
                        Attendance.builder().employee(employees.get(3)).attendDate(LocalDate.now().minusDays(1)).status(AttendanceStatus.PRESENT).source("手动录入").remark("正常").build()
                ));

                housingSubsidyRepository.saveAll(List.of(
                        HousingSubsidy.builder().employee(employees.get(0)).amount(new BigDecimal("800")).month(YearMonth.now().atDay(1)).status(HousingSubsidyStatus.PAID).remark("已发放").build(),
                        HousingSubsidy.builder().employee(employees.get(1)).amount(new BigDecimal("1000")).month(YearMonth.now().atDay(1)).status(HousingSubsidyStatus.PENDING).remark("待审批").build(),
                        HousingSubsidy.builder().employee(employees.get(3)).amount(new BigDecimal("1200")).month(YearMonth.now().minusMonths(1).atDay(1)).status(HousingSubsidyStatus.PAID).remark("正常发放").build()
                ));
            }
        };
    }

    private void seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        if (userRepository.count() > 0) {
            return;
        }
        userRepository.saveAll(List.of(
                User.builder().username("admin").passwordHash(passwordEncoder.encode("123456")).displayName("系统管理员").role(UserRole.ADMIN).enabled(true).build(),
                User.builder().username("hr").passwordHash(passwordEncoder.encode("123456")).displayName("人事专员").role(UserRole.HR).enabled(true).build()
        ));
    }
}

