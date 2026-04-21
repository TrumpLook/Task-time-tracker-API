package com.timetracker.task_time_tracker.dto.timerecord;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Тело запроса для создания записи времени")
public class CreateTimeRecordDto {

    @Schema(description = "Идентификатор сотрудника", example = "101")
    @NotNull(message = "Employee id must not be null")
    private Long employeeId;

    @Schema(description = "Идентификатор задачи", example = "1")
    @NotNull(message = "Task id must not be null")
    private Long taskId;

    @Schema(description = "Время начала работы", example = "2026-04-21T09:00:00")
    @NotNull(message = "Start time must not be null")
    private LocalDateTime startTime;

    @Schema(description = "Время окончания работы", example = "2026-04-21T11:30:00")
    @NotNull(message = "End time must not be null")
    private LocalDateTime endTime;

    @Schema(description = "Необязательное описание выполненной работы", example = "Реализованы DTO, валидация и контроллеры", maxLength = 2000)
    @Size(max = 2000, message = "Description must be at most 2000 characters")
    private String description;

    @Schema(hidden = true)
    @AssertTrue(message = "End time must be after start time")
    public boolean isValidTimeRange() {
        if (startTime == null || endTime == null) {
            return true;
        }
        return endTime.isAfter(startTime);
    }
}
