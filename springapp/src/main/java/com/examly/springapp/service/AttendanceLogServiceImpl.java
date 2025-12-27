package com.examly.springapp.service;

import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.repository.AttendanceLogRepository;
import com.examly.springapp.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository attendanceLogRepository;

    @Override
    public AttendanceLog addAttendanceLog(AttendanceLog attendanceLog) {
        return attendanceLogRepository.save(attendanceLog);
    }

    @Override
    public List<AttendanceLog> getAllAttendanceLogs() {
        return attendanceLogRepository.findAll();
    }

    @Override
    public AttendanceLog updateAttendanceLog(Long id, AttendanceLog attendanceLog) {
        if (!attendanceLogRepository.existsById(id)) {
            throw new ResourceNotFoundException("AttendanceLog not found with id: " + id);
        }
        attendanceLog.setId(id);
        return attendanceLogRepository.save(attendanceLog);
    }
}
