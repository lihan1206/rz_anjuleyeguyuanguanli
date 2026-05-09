package com.anjuleye.guyuanguanli.repository;

import com.anjuleye.guyuanguanli.entity.HousingSubsidy;
import com.anjuleye.guyuanguanli.entity.enums.HousingSubsidyStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface HousingSubsidyRepository extends JpaRepository<HousingSubsidy, Long> {

    Page<HousingSubsidy> findByEmployee_Id(Long employeeId, Pageable pageable);

    List<HousingSubsidy> findByEmployee_IdOrderByMonthDesc(Long employeeId);

    long countByStatus(HousingSubsidyStatus status);

    List<HousingSubsidy> findByMonthBetween(LocalDate start, LocalDate end);

    List<HousingSubsidy> findTop5ByOrderByCreatedAtDesc();
}

