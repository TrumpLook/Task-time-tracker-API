package com.timetracker.task_time_tracker.controller;

import com.timetracker.task_time_tracker.dto.timerecord.CreateTimeRecordDto;
import com.timetracker.task_time_tracker.dto.timerecord.TimeRecordResponseDto;
import com.timetracker.task_time_tracker.entity.TimeRecord;
import com.timetracker.task_time_tracker.exception.ApiErrorResponse;
import com.timetracker.task_time_tracker.service.TimeRecordService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/time-records")
@Tag(name = "Учет времени", description = "Операции для создания записей времени и получения данных по затраченному времени")
@SecurityRequirement(name = "bearerAuth")
public class TimeRecordController {

    private final TimeRecordService timeRecordService;

    public TimeRecordController(TimeRecordService timeRecordService) {
        this.timeRecordService = timeRecordService;
    }

    @PostMapping
    @Operation(summary = "Создать запись времени", description = "Создает новую запись о затраченном сотрудником времени по задаче")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Запись времени успешно создана",
                    content = @Content(schema = @Schema(implementation = TimeRecordResponseDto.class))),
            @ApiResponse(responseCode = "400", description = "Некорректное тело запроса",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Отсутствует или некорректен Bearer токен",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<TimeRecordResponseDto> createTimeRecord(@Valid @RequestBody CreateTimeRecordDto dto){
        var timeRecord = new TimeRecord();
        timeRecord.setTaskId(dto.getTaskId());
        timeRecord.setEmployeeId(dto.getEmployeeId());
        timeRecord.setDescription(dto.getDescription());
        timeRecord.setStartTime(dto.getStartTime());
        timeRecord.setEndTime(dto.getEndTime());

        timeRecordService.insert(timeRecord);

        return ResponseEntity.status(HttpStatus.CREATED).body(mapToResponseDto(timeRecord));
    }

    @GetMapping
    @Operation(
            summary = "Получить записи времени сотрудника за период",
            description = "Возвращает все записи времени сотрудника в рамках указанного временного интервала"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Записи времени успешно получены",
                    content = @Content(array = @ArraySchema(schema = @Schema(implementation = TimeRecordResponseDto.class)))),
            @ApiResponse(responseCode = "400", description = "Некорректные параметры запроса",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Отсутствует или некорректен Bearer токен",
                    content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public ResponseEntity<List<TimeRecordResponseDto>> getTimeRecordsByEmployeeAndPeriod(
            @Parameter(description = "Идентификатор сотрудника", example = "101")
            @RequestParam Long employeeId,
            @Parameter(description = "Начало отчетного периода в формате ISO date-time", example = "2026-04-01T00:00:00")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime periodStart,
            @Parameter(description = "Конец отчетного периода в формате ISO date-time", example = "2026-04-30T23:59:59")
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime periodEnd
    ) {
        List<TimeRecord> timeRecords = timeRecordService.findByEmployeeIdAndPeriod(
                employeeId,
                periodStart,
                periodEnd
        );

        List<TimeRecordResponseDto> response = timeRecords.stream()
                .map(this::mapToResponseDto)
                .toList();

        return ResponseEntity.ok(response);
    }

    private TimeRecordResponseDto mapToResponseDto(TimeRecord timeRecord){
        return new TimeRecordResponseDto(
                timeRecord.getId(),
                timeRecord.getEmployeeId(),
                timeRecord.getTaskId(),
                timeRecord.getStartTime(),
                timeRecord.getEndTime(),
                timeRecord.getDescription()
        );
    }
}
