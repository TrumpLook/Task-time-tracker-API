package com.timetracker.task_time_tracker.repository;

import com.timetracker.task_time_tracker.entity.Task;
import com.timetracker.task_time_tracker.entity.TimeRecord;
import com.timetracker.task_time_tracker.enums.TaskStatus;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.boot.test.autoconfigure.MybatisTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Testcontainers(disabledWithoutDocker = true)
@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TimeRecordRepositoryMapperIntegrationTest {

    @Container
    static final PostgreSQLContainer<?> POSTGRES = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("timetracker_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
        registry.add("spring.datasource.driver-class-name", POSTGRES::getDriverClassName);
        registry.add("spring.sql.init.mode", () -> "always");
        registry.add("spring.sql.init.schema-locations", () -> "classpath:schema.sql");
    }

    @Autowired
    private TaskRepositoryMapper taskRepositoryMapper;

    @Autowired
    private TimeRecordRepositoryMapper timeRecordRepositoryMapper;

    @Test
    void insertAndFindByIdShouldPersistTimeRecord() {
        Task task = new Task(null, "Задача для time record", "Проверка связи с task", TaskStatus.NEW);
        taskRepositoryMapper.insert(task);

        TimeRecord timeRecord = new TimeRecord(
                null,
                101L,
                task.getId(),
                LocalDateTime.of(2026, 4, 21, 9, 0),
                LocalDateTime.of(2026, 4, 21, 11, 30),
                "Реализована интеграция с БД"
        );

        timeRecordRepositoryMapper.insert(timeRecord);

        assertNotNull(timeRecord.getId());

        TimeRecord savedTimeRecord = timeRecordRepositoryMapper.findById(timeRecord.getId());

        assertNotNull(savedTimeRecord);
        assertEquals(timeRecord.getId(), savedTimeRecord.getId());
        assertEquals(101L, savedTimeRecord.getEmployeeId());
        assertEquals(task.getId(), savedTimeRecord.getTaskId());
        assertEquals("Реализована интеграция с БД", savedTimeRecord.getDescription());
    }

    @Test
    void findByEmployeeIdAndPeriodShouldReturnOnlyRecordsWithinPeriod() {
        Task task = new Task(null, "Фильтрация time record", "Проверка периода", TaskStatus.NEW);
        taskRepositoryMapper.insert(task);

        TimeRecord aprilRecord = new TimeRecord(
                null,
                777L,
                task.getId(),
                LocalDateTime.of(2026, 4, 10, 10, 0),
                LocalDateTime.of(2026, 4, 10, 12, 0),
                "Апрельская запись"
        );
        TimeRecord mayRecord = new TimeRecord(
                null,
                777L,
                task.getId(),
                LocalDateTime.of(2026, 5, 2, 10, 0),
                LocalDateTime.of(2026, 5, 2, 12, 0),
                "Майская запись"
        );

        timeRecordRepositoryMapper.insert(aprilRecord);
        timeRecordRepositoryMapper.insert(mayRecord);

        List<TimeRecord> records = timeRecordRepositoryMapper.findByEmployeeIdAndPeriod(
                777L,
                LocalDateTime.of(2026, 4, 1, 0, 0),
                LocalDateTime.of(2026, 4, 30, 23, 59)
        );

        assertEquals(1, records.size());
        assertEquals("Апрельская запись", records.getFirst().getDescription());
        assertEquals(aprilRecord.getId(), records.getFirst().getId());
    }
}
