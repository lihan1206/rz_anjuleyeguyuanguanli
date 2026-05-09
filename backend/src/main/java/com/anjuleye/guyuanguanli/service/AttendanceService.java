package com.anjuleye.guyuanguanli.service;

import com.anjuleye.guyuanguanli.common.PageResponse;
import com.anjuleye.guyuanguanli.dto.attendance.AttendanceRequest;
import com.anjuleye.guyuanguanli.dto.attendance.AttendanceResponse;
import com.anjuleye.guyuanguanli.entity.Attendance;
import com.anjuleye.guyuanguanli.entity.Employee;
import com.anjuleye.guyuanguanli.entity.enums.AttendanceStatus;
import com.anjuleye.guyuanguanli.exception.NotFoundException;
import com.anjuleye.guyuanguanli.repository.AttendanceRepository;
import com.anjuleye.guyuanguanli.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    @Transactional(readOnly = true)
    public PageResponse<AttendanceResponse> page(Long employeeId, int page, int size) {
        Pageable pageable = PageRequest.of(Math.max(page - 1, 0), size, Sort.by(Sort.Direction.DESC, "attendDate"));
        Page<Attendance> result = employeeId == null ? attendanceRepository.findAll(pageable) : attendanceRepository.findByEmployee_Id(employeeId, pageable);
        return new PageResponse<>(result.map(this::toResponse).getContent(), result.getTotalElements(), page, size);
    }

    @Transactional
    public AttendanceResponse create(AttendanceRequest request) {
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        Attendance attendance = Attendance.builder()
                .employee(employee)
                .attendDate(request.attendDate())
                .status(AttendanceStatus.valueOf(request.status()))
                .source(request.source())
                .remark(request.remark())
                .build();
        return toResponse(attendanceRepository.save(attendance));
    }

    @Transactional
    public AttendanceResponse update(Long id, AttendanceRequest request) {
        Attendance attendance = attendanceRepository.findById(id).orElseThrow(() -> new NotFoundException("考勤记录不存在"));
        Employee employee = employeeRepository.findById(request.employeeId()).orElseThrow(() -> new NotFoundException("员工不存在"));
        attendance.setEmployee(employee);
        attendance.setAttendDate(request.attendDate());
        attendance.setStatus(AttendanceStatus.valueOf(request.status()));
        attendance.setSource(request.source());
        attendance.setRemark(request.remark());
        return toResponse(attendanceRepository.save(attendance));
    }

    @Transactional
    public void delete(Long id) {
        if (!attendanceRepository.existsById(id)) {
            throw new NotFoundException("考勤记录不存在");
        }
        attendanceRepository.deleteById(id);
    }

    private AttendanceResponse toResponse(Attendance attendance) {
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
}
