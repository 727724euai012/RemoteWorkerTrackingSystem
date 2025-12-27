package com.examly.springapp.controller;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    @Autowired
    private AttendanceLogService attendanceLogService;

    @PostMapping
    public ResponseEntity<AttendanceLog> addAttendanceLog(@RequestBody AttendanceLog attendanceLog) {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceLogService.addAttendanceLog(attendanceLog));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceLog> updateAttendanceLog(@PathVariable Long id,
            @RequestBody AttendanceLog attendanceLog) {
        return ResponseEntity.ok(attendanceLogService.updateAttendanceLog(id, attendanceLog));
    }

    @GetMapping
    public ResponseEntity<List<AttendanceLog>> getAllAttendanceLogs() {
        return ResponseEntity.ok(attendanceLogService.getAllAttendanceLogs());
    }
}
