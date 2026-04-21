package com.timetracker.task_time_tracker.repository;

import com.timetracker.task_time_tracker.entity.Task;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Testcontainers(disabledWithoutDocker = true)
@MybatisTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TaskRepositoryMapperIntegrationTest {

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

    @Test
    void insertAndFindByIdShouldPersistTask() {
        Task task = new Task(null, "Интеграционный тест", "Проверка insert/findById", TaskStatus.NEW);

        taskRepositoryMapper.insert(task);

        assertNotNull(task.getId());

        Task savedTask = taskRepositoryMapper.findById(task.getId());

        assertNotNull(savedTask);
        assertEquals(task.getId(), savedTask.getId());
        assertEquals("Интеграционный тест", savedTask.getName());
        assertEquals("Проверка insert/findById", savedTask.getDescription());
        assertEquals(TaskStatus.NEW, savedTask.getStatus());
    }

    @Test
    void updateStatusShouldChangePersistedStatus() {
        Task task = new Task(null, "Смена статуса", "Проверка updateStatus", TaskStatus.NEW);
        taskRepositoryMapper.insert(task);

        taskRepositoryMapper.updateStatus(task.getId(), TaskStatus.DONE);

        Task updatedTask = taskRepositoryMapper.findById(task.getId());

        assertNotNull(updatedTask);
        assertEquals(TaskStatus.DONE, updatedTask.getStatus());
    }
}
