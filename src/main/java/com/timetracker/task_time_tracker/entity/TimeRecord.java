package com.timetracker.task_time_tracker.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TimeRecord {
    private Long id;

    private Long employeeId;

    private Long taskId;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String description;

}
