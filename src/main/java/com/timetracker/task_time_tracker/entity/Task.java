package com.timetracker.task_time_tracker.entity;


import com.timetracker.task_time_tracker.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {

    private Long id;

    private String name;

    private String description;

    private TaskStatus status;
}
