package com.anjuleye.guyuanguanli.repository;

import com.anjuleye.guyuanguanli.entity.Salary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SalaryRepository extends JpaRepository<Salary, Long> {

    Page<Salary> findByEmployee_Id(Long employeeId, Pageable pageable);

    List<Salary> findByEmployee_IdOrderByPayMonthDesc(Long employeeId);

    List<Salary> findByPayMonthBetween(LocalDate start, LocalDate end);

    List<Salary> findTop5ByOrderByCreatedAtDesc();
}

