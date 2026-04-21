package com.timetracker.task_time_tracker.dto.task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Тело запроса для создания задачи")
public class CreateTaskDto {

    @Schema(description = "Название задачи", example = "Реализовать эндпоинты задач", maxLength = 200)
    @NotBlank(message = "Task name must not be blank")
    @Size(max = 200, message = "Task name must be at most 200 characters")
    private String name;

    @Schema(description = "Необязательное описание задачи", example = "Реализовать создание, получение и обновление статуса задачи", maxLength = 2000)
    @Size(max = 2000, message = "Task description must be at most 2000 characters")
    private String description;
}
