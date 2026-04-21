package com.timetracker.task_time_tracker.dto.task;

import com.timetracker.task_time_tracker.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Тело ответа с данными задачи")
public class TaskResponseDto {

    @Schema(description = "Идентификатор задачи", example = "1")
    private Long id;

    @Schema(description = "Название задачи", example = "Реализовать эндпоинты задач")
    private String name;

    @Schema(description = "Описание задачи", example = "Реализовать создание, получение и обновление статуса задачи")
    private String description;

    @Schema(description = "Текущий статус задачи", example = "IN_PROGRESS")
    private TaskStatus status;
}
