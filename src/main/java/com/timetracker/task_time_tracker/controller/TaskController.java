package com.timetracker.task_time_tracker.controller;

import com.timetracker.task_time_tracker.dto.task.CreateTaskDto;
import com.timetracker.task_time_tracker.dto.task.TaskResponseDto;
import com.timetracker.task_time_tracker.dto.task.UpdateTaskStatusDto;
import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import com.timetracker.task_time_tracker.exception.ApiErrorResponse;
import com.timetracker.task_time_tracker.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@Tag(name = "Задачи", description = "Операции для создания, получения и изменения задач")
@SecurityRequirement(name = "bearerAuth")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    @Operation(summary = "Создать задачу", description = "Создает новую задачу со статусом NEW")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Задача успешно создана",
                    content = @Content(schema = @Schema(implementation = TaskResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Некорректное тело запроса",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Отсутствует или некорректен Bearer токен",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody CreateTaskDto dto) {
        var task = new Task();
        task.setName(dto.getName());
        task.setDescription(dto.getDescription());
        task.setStatus(TaskStatus.NEW);

        taskService.insert(task);

        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponseDto(task));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить задачу по идентификатору", description = "Возвращает информацию о задаче по ее идентификатору")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Задача найдена",
                    content = @Content(schema = @Schema(implementation = TaskResponseDto.class))),
            @ApiResponse(responseCode = "404", description = "Задача не найдена",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Отсутствует или некорректен Bearer токен",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id) {
        Task task = taskService.findById(id);
        return ResponseEntity.ok(mapToResponseDto(task));
    }

    @PatchMapping("/{id}/status")
    @Operation(summary = "Изменить статус задачи", description = "Обновляет статус существующей задачи")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Статус задачи обновлен",
                    content = @Content(schema = @Schema(implementation = TaskResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Некорректное тело запроса",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Задача не найдена",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Отсутствует или некорректен Bearer токен",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<TaskResponseDto> updateTaskStatus(
            @Parameter(description = "Идентификатор задачи", example = "10000") @PathVariable Long id,
            @Valid @RequestBody UpdateTaskStatusDto dto
    ) {
        taskService.updateStatus(id, dto.getStatus());
        Task updatedTask = taskService.findById(id);

        return ResponseEntity.ok(mapToResponseDto(updatedTask));
    }

    private TaskResponseDto mapToResponseDto(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getStatus()
        );
    }
}
