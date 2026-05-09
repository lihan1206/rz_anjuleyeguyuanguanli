package com.anjuleye.guyuanguanli.repository;

import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.enums.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {

    Optional<Employee> findByEmployeeNo(String employeeNo);

    long countByStatus(EmployeeStatus status);

    List<Employee> findTop5ByOrderByCreatedAtDesc();
}

