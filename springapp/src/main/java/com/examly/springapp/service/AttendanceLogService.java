package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import java.util.List;
import java.util.Optional;

public interface AttendanceLogService {
    AttendanceLog addAttendanceLog(AttendanceLog attendanceLog);

    List<AttendanceLog> getAllAttendanceLogs();

    AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog);
}
