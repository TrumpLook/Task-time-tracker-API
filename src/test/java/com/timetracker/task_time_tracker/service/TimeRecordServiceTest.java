package com.timetracker.task_time_tracker.service;

import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.entity.TimeRecord;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import com.timetracker.task_time_tracker.exception.ResourceNotFoundException;
import com.timetracker.task_time_tracker.repository.TimeRecordRepositoryMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TimeRecordServiceTest {

    @Mock
    private TimeRecordRepositoryMapper timeRecordRepositoryMapper;

    @Mock
    private TaskService taskService;

    @InjectMocks
    private TimeRecordService timeRecordService;

    @Test
    void insertShouldDelegateToRepository() {
        TimeRecord timeRecord = new TimeRecord(
                null,
                100L,
                10L,
                LocalDateTime.of(2026, 4, 21, 9, 0),
                LocalDateTime.of(2026, 4, 21, 11, 0),
                "Worked on API"
        );
        when(taskService.findById(10L)).thenReturn(new Task(10L, "Task", "Description", TaskStatus.NEW));

        timeRecordService.insert(timeRecord);

        verify(taskService).findById(10L);
        verify(timeRecordRepositoryMapper).insert(timeRecord);
    }

    @Test
    void insertShouldThrowWhenTaskDoesNotExist() {
        TimeRecord timeRecord = new TimeRecord(
                null,
                100L,
                99L,
                LocalDateTime.of(2026, 4, 21, 9, 0),
                LocalDateTime.of(2026, 4, 21, 11, 0),
                "Worked on API"
        );
        when(taskService.findById(99L)).thenThrow(new ResourceNotFoundException("Task with id 99 not found"));

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> timeRecordService.insert(timeRecord)
        );

        assertEquals("Task with id 99 not found", exception.getMessage());
        verify(taskService).findById(99L);
        verify(timeRecordRepositoryMapper, never()).insert(timeRecord);
    }

    @Test
    void findByIdShouldReturnTimeRecordWhenItExists() {
        TimeRecord expectedRecord = new TimeRecord(
                1L,
                100L,
                10L,
                LocalDateTime.of(2026, 4, 21, 9, 0),
                LocalDateTime.of(2026, 4, 21, 11, 0),
                "Worked on API"
        );
        when(timeRecordRepositoryMapper.findById(1L)).thenReturn(expectedRecord);

        TimeRecord actualRecord = timeRecordService.findById(1L);

        assertSame(expectedRecord, actualRecord);
        verify(timeRecordRepositoryMapper).findById(1L);
    }

    @Test
    void findByIdShouldThrowWhenTimeRecordDoesNotExist() {
        when(timeRecordRepositoryMapper.findById(55L)).thenReturn(null);

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> timeRecordService.findById(55L)
        );

        assertEquals("Time record with id 55 not found", exception.getMessage());
        verify(timeRecordRepositoryMapper).findById(55L);
    }

    @Test
    void findByEmployeeIdAndPeriodShouldReturnRepositoryResult() {
        Long employeeId = 100L;
        LocalDateTime periodStart = LocalDateTime.of(2026, 4, 1, 0, 0);
        LocalDateTime periodEnd = LocalDateTime.of(2026, 4, 30, 23, 59);
        List<TimeRecord> expectedRecords = List.of(
                new TimeRecord(
                        1L,
                        employeeId,
                        10L,
                        LocalDateTime.of(2026, 4, 21, 9, 0),
                        LocalDateTime.of(2026, 4, 21, 11, 0),
                        "Worked on API"
                )
        );
        when(timeRecordRepositoryMapper.findByEmployeeIdAndPeriod(employeeId, periodStart, periodEnd))
                .thenReturn(expectedRecords);

        List<TimeRecord> actualRecords = timeRecordService.findByEmployeeIdAndPeriod(employeeId, periodStart, periodEnd);

        assertSame(expectedRecords, actualRecords);
        verify(timeRecordRepositoryMapper).findByEmployeeIdAndPeriod(employeeId, periodStart, periodEnd);
    }
}
