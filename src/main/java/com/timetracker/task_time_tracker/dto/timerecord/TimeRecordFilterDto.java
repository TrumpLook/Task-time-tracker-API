package com.timetracker.task_time_tracker.dto.timerecord;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TimeRecordFilterDto {

    @NotNull(message = "Employee id must not be null")
    private Long employeeId;

    @NotNull(message = "Period start must not be null")
    private LocalDateTime periodStart;

    @NotNull(message = "Period end must not be null")
    private LocalDateTime periodEnd;

    @AssertTrue(message = "Period end must be after period start")
    public boolean isValidPeriod() {
        if (periodStart == null || periodEnd == null) {
            return true;
        }
        return periodEnd.isAfter(periodStart);
    }
}
