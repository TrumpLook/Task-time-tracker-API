package com.timetracker.task_time_tracker.dto.task;

import com.timetracker.task_time_tracker.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Тело запроса для изменения статуса задачи")
public class UpdateTaskStatusDto {

    @Schema(description = "Новый статус задачи", example = "DONE")
    @NotNull(message = "Task status must not be null")
    private TaskStatus status;
}
