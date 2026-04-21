package com.timetracker.task_time_tracker.service;

import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import com.timetracker.task_time_tracker.exception.ResourceNotFoundException;
import com.timetracker.task_time_tracker.repository.TaskRepositoryMapper;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepositoryMapper taskRepositoryMapper;

    public TaskService(TaskRepositoryMapper taskRepositoryMapper) {
        this.taskRepositoryMapper = taskRepositoryMapper;
    }

    public void insert(Task task){
        taskRepositoryMapper.insert(task);
    }

    public Task findById(Long id){
        Task task = taskRepositoryMapper.findById(id);
        if (task == null) {
            throw new ResourceNotFoundException("Task with id " + id + " not found");
        }
        return task;
    }

    public void updateStatus(Long id, TaskStatus status){
        findById(id);
        taskRepositoryMapper.updateStatus(id, status);
    }

}
