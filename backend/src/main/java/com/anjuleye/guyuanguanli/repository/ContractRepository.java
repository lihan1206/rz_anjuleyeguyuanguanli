package com.anjuleye.guyuanguanli.repository;

import com.anjuleye.guyuanguanli.entity.Contract;
import com.anjuleye.guyuanguanli.entity.enums.ContractStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ContractRepository extends JpaRepository<Contract, Long> {

    Page<Contract> findByEmployee_Id(Long employeeId, Pageable pageable);

    List<Contract> findByEmployee_IdOrderByStartDateDesc(Long employeeId);

    long countByStatus(ContractStatus status);

    long countByEndDateBetween(LocalDate start, LocalDate end);

    List<Contract> findTop5ByOrderByCreatedAtDesc();
}

