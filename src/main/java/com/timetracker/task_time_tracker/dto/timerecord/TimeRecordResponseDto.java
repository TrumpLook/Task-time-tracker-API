package com.timetracker.task_time_tracker.dto.timerecord;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Тело ответа с данными записи времени")
public class TimeRecordResponseDto {

    @Schema(description = "Идентификатор записи времени", example = "15")
    private Long id;

    @Schema(description = "Идентификатор сотрудника", example = "101")
    private Long employeeId;

    @Schema(description = "Идентификатор задачи", example = "1")
    private Long taskId;

    @Schema(description = "Время начала работы", example = "2026-04-21T09:00:00")
    private LocalDateTime startTime;

    @Schema(description = "Время окончания работы", example = "2026-04-21T11:30:00")
    private LocalDateTime endTime;

    @Schema(description = "Описание выполненной работы", example = "Реализованы DTO, валидация и контроллеры")
    private String description;
}
