# Task Time Tracker API

REST API для учета рабочего времени сотрудников по задачам.

## Реализованный функционал

- создание задачи
- получение задачи по идентификатору
- изменение статуса задачи
- создание записи о затраченном времени сотрудника на задачу
- получение записей о затраченном времени сотрудника за период
- валидация входных DTO
- обработка ошибок через `@RestControllerAdvice`
- Swagger / OpenAPI документация
- Bearer Authentication через JWT-фильтр
- unit-тесты сервисов
- интеграционные тесты DAO-слоя с PostgreSQL через Testcontainers

## Структура API

### Задачи

- `POST /api/tasks` - создать задачу
- `GET /api/tasks/{id}` - получить задачу по id
- `PATCH /api/tasks/{id}/status` - изменить статус задачи

### Учет времени

- `POST /api/time-records` - создать запись времени
- `GET /api/time-records?employeeId=...&periodStart=...&periodEnd=...` - получить записи времени сотрудника за период

## Требования для запуска

- Java 21
- Docker Desktop или локальный PostgreSQL
- для интеграционных тестов нужен запущенный Docker

## Конфигурация

Приложение использует переменные окружения с дефолтными значениями из [application.properties](/C:/SdekTask/task-time-tracker/src/main/resources/application.properties).

По умолчанию используются значения:

- `DB_URL=jdbc:postgresql://localhost:5432/timetracker`
- `DB_USERNAME=timetracker`
- `DB_PASSWORD=timetracker`

Схема БД создается автоматически из файла [schema.sql](/C:/SdekTask/task-time-tracker/src/main/resources/schema.sql).


## Запуск приложения

Запустить PostgreSQL контейнер в Docker. Выполнить из корня проекта:

```powershell
.\mvnw.cmd spring-boot:run
```

Если нужны свои параметры окружения:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/timetracker"
$env:DB_USERNAME="timetracker"
$env:DB_PASSWORD="timetracker"
.\mvnw.cmd spring-boot:run
```

## Тестовые запросы

В проект добавлена Postman collection:

- [Task Time Tracker API.postman_collection.json](/C:/SdekTask/task-time-tracker/postman/Task%20Time%20Tracker%20API.postman_collection.json)

## Запуск тестов

Все тесты:

```powershell
.\mvnw.cmd test
```

Только unit-тесты сервисов:

```powershell
.\mvnw.cmd -Dtest=TaskServiceTest,TimeRecordServiceTest test
```

Только интеграционные тесты DAO-слоя:

```powershell
.\mvnw.cmd -Dtest=TaskRepositoryMapperIntegrationTest,TimeRecordRepositoryMapperIntegrationTest test
```
## JWT

Поддержка Bearer JWT в проекте реализована через фильтр.
Для проверки API токен не обязателен.

Если в запросе передан заголовок `Authorization: Bearer <jwt-token>`,
токен будет провалидирован. Если заголовок не передан, запросы к API
все равно доступны.

## Примечания

- при создании `TimeRecord` дополнительно проверяется существование `taskId`
- если задача или запись времени не найдены, API возвращает `404`
- если DTO не проходит валидацию, API возвращает `400`

