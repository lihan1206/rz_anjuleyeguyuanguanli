package com.anjuleye.guyuanguanli.repository;

import com.anjuleye.guyuanguanli.entity.Attendance;
import com.anjuleye.guyuanguanli.entity.enums.AttendanceStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {

    Page<Attendance> findByEmployee_Id(Long employeeId, Pageable pageable);

    List<Attendance> findByEmployee_IdOrderByAttendDateDesc(Long employeeId);

    long countByStatus(AttendanceStatus status);

    long countByAttendDateBetween(LocalDate start, LocalDate end);

    List<Attendance> findByAttendDateBetween(LocalDate start, LocalDate end);

    List<Attendance> findTop5ByOrderByCreatedAtDesc();
}

