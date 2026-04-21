package com.timetracker.task_time_tracker.service;

import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import com.timetracker.task_time_tracker.exception.ResourceNotFoundException;
import com.timetracker.task_time_tracker.repository.TaskRepositoryMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TaskServiceTest {

    @Mock
    private TaskRepositoryMapper taskRepositoryMapper;

    @InjectMocks
    private TaskService taskService;

    @Test
    void insertShouldDelegateToRepository() {
        Task task = new Task(null, "New task", "Description", TaskStatus.NEW);

        taskService.insert(task);

        verify(taskRepositoryMapper).insert(task);
    }

    @Test
    void findByIdShouldReturnTaskWhenItExists() {
        Task expectedTask = new Task(1L, "Task", "Description", TaskStatus.IN_PROGRESS);
        when(taskRepositoryMapper.findById(1L)).thenReturn(expectedTask);

        Task actualTask = taskService.findById(1L);

        assertSame(expectedTask, actualTask);
        verify(taskRepositoryMapper).findById(1L);
    }

    @Test
    void findByIdShouldThrowWhenTaskDoesNotExist() {
        when(taskRepositoryMapper.findById(42L)).thenReturn(null);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.findById(42L)
        );

        assertEquals("Task with id 42 not found", exception.getMessage());
        verify(taskRepositoryMapper).findById(42L);
    }

    @Test
    void updateStatusShouldCheckTaskExistsAndUpdateStatus() {
        Task existingTask = new Task(5L, "Task", "Description", TaskStatus.NEW);
        when(taskRepositoryMapper.findById(5L)).thenReturn(existingTask);

        taskService.updateStatus(5L, TaskStatus.DONE);

        verify(taskRepositoryMapper).findById(5L);
        verify(taskRepositoryMapper).updateStatus(5L, TaskStatus.DONE);
    }

    @Test
    void updateStatusShouldThrowWhenTaskDoesNotExist() {
        when(taskRepositoryMapper.findById(99L)).thenReturn(null);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> taskService.updateStatus(99L, TaskStatus.DONE)
        );

        assertEquals("Task with id 99 not found", exception.getMessage());
        verify(taskRepositoryMapper).findById(99L);
        verify(taskRepositoryMapper, never()).updateStatus(99L, TaskStatus.DONE);
    }
}
