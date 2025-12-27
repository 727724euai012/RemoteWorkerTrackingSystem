package com.examly.springapp.controller;

import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService dailyAttendanceSummaryService;

    @PostMapping("/create")
    public ResponseEntity<DailyAttendanceSummary> createSummary(@RequestBody DailyAttendanceSummary summary) {
        return ResponseEntity.ok(dailyAttendanceSummaryService.createSummary(summary));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getByEmployeeId(
            @PathVariable Long employeeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(dailyAttendanceSummaryService.getSummaryByEmployeeId(employeeId, pageable));
    }

    @GetMapping("/employee/code/{employeeCode}")
    public ResponseEntity<Page<DailyAttendanceSummary>> getByEmployeeCode(
            @PathVariable String employeeCode,
            @RequestParam String startDate,
            @RequestParam String endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        return ResponseEntity.ok(
                dailyAttendanceSummaryService.getSummaryByEmployeeCodeAndDateRange(employeeCode, start, end, pageable));
    }
}
