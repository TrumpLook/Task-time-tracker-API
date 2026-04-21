package com.timetracker.task_time_tracker.service;

import com.timetracker.task_time_tracker.entity.TimeRecord;
import com.timetracker.task_time_tracker.exception.ResourceNotFoundException;
import com.timetracker.task_time_tracker.repository.TimeRecordRepositoryMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TimeRecordService {
    private final TimeRecordRepositoryMapper timeRecordRepositoryMapper;
    private final TaskService taskService;

    public TimeRecordService(TimeRecordRepositoryMapper timeRecordRepositoryMapper, TaskService taskService) {
        this.timeRecordRepositoryMapper = timeRecordRepositoryMapper;
        this.taskService = taskService;
    }

    public void insert(TimeRecord timeRecord){
        taskService.findById(timeRecord.getTaskId());
        timeRecordRepositoryMapper.insert(timeRecord);
    }

    public TimeRecord findById(Long id){
        TimeRecord timeRecord = timeRecordRepositoryMapper.findById(id);
        if (timeRecord == null) {
            throw new ResourceNotFoundException("Time record with id " + id + " not found");
        }
        return timeRecord;
    }

    public List<TimeRecord> findByEmployeeIdAndPeriod(Long id, LocalDateTime periodStart, LocalDateTime periodEnd){
        return timeRecordRepositoryMapper.findByEmployeeIdAndPeriod(id, periodStart, periodEnd);
    }
}
