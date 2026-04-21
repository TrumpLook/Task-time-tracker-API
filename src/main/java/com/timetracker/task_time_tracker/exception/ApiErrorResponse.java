package com.timetracker.task_time_tracker.exception;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Стандартное тело ответа с ошибкой API")
public record ApiErrorResponse(
    @Schema(description = "Время формирования ошибки", example = "2026-04-21T18:30:00") LocalDateTime timestamp,
    @Schema(description = "HTTP статус-код", example = "400") int status,
    @Schema(description = "Текст HTTP статуса", example = "Bad Request") String error,
    @Schema(description = "Описание ошибки", example = "Validation failed") String message,
    @Schema(description = "Путь запроса, на котором произошла ошибка", example = "/api/tasks") String path,
    @Schema(description = "Ошибки валидации по полям запроса") Map<String, String> validationErrors
) {
}
