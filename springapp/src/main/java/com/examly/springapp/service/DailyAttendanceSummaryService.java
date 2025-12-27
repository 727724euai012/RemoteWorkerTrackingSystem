package com.examly.springapp.service;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.model.Employee;
import com.examly.springapp.repository.EmployeeRepository;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository dailyAttendanceSummaryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public DailyAttendanceSummary createSummary(DailyAttendanceSummary summary) {
        return dailyAttendanceSummaryRepository.save(summary);
    }

    public Page<DailyAttendanceSummary> getSummaryByEmployeeId(Long employeeId, Pageable pageable) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + employeeId));
        return dailyAttendanceSummaryRepository.findByEmployeeCode(employee.getEmpCode(), pageable);
    }

    public Page<DailyAttendanceSummary> getSummaryByEmployeeCodeAndDateRange(String employeeCode, LocalDate startDate,
            LocalDate endDate, Pageable pageable) {
        return dailyAttendanceSummaryRepository.findByEmployeeCodeAndDateBetween(employeeCode, startDate, endDate,
                pageable);
    }
}
