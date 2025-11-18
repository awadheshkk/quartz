# Quartz demo application

This is a small Spring Boot demo that shows how to store scheduler configuration in a database and dynamically schedule jobs at runtime using Quartz.

## Prerequisites

- Java 17+ (or the version configured in `pom.xml`) installed and available on PATH
- Maven wrapper (`./mvnw`) is included so you don't need a global Maven install
- A running database if you want persistent storage (the project may be configured for an in-memory DB by default)

## Build

From the project root run:

```bash
./mvnw -DskipTests package
```

## Run

Start the application with:

```bash
./mvnw spring-boot:run
```

By default the app runs on port 8080. You can change configuration in `src/main/resources/application.properties` or `application.yml`.

## REST endpoints

The project exposes a controller to manage scheduler configuration and to trigger scheduling from the database.

- Save a scheduler config (POST JSON):

  POST /scheduler-config/save

  Example:

  ```bash
  curl -X POST http://localhost:8080/scheduler-config/save \
    -H "Content-Type: application/json" \
    -d '{"id":null,"name":"my-job","cronExpression":"0/30 * * * * ?","active":true, "jobClass":"com.quartz.demo.job.EmailJob"}'
  ```

- Get a scheduler config by id:

  GET /scheduler-config/{id}

  Example:

  ```bash
  curl http://localhost:8080/scheduler-config/1
  ```

- Get all active configs:

  GET /scheduler-config/active

  Example:

  ```bash
  curl http://localhost:8080/scheduler-config/active
  ```

- Schedule jobs from the database (triggers the service that reads configs and registers jobs with Quartz):

  POST /scheduler-config/schedule-from-db

  Example:

  ```bash
  curl -X POST http://localhost:8080/scheduler-config/schedule-from-db
  ```

This endpoint calls `DynamicJobSchedulerService.scheduleJobsFromDb()` and will return 200 on success or 500 if scheduling fails.

## How it works (high level)

- `SchedulerConfigEntity` represents a persisted job configuration (cron expression, job class, active flag, etc.).
- `SchedulerConfigService` provides save/get/findActive operations against the repository.
- `DynamicJobSchedulerService` (and related `JobScheduler`) reads active configs and registers Quartz jobs/triggers dynamically.

## Troubleshooting

- If jobs do not fire, check that the saved config has `active: true` and a valid `cronExpression`.
- Check application logs for scheduler errors and exceptions. You can enable debug logging in `application.properties`.
- If you change job class names, ensure the class is on the application classpath and implements the Quartz `Job` interface.

## Next steps / Improvements

- Add integration tests around `DynamicJobSchedulerService` and controller endpoints.
- Add DTOs and validation for incoming scheduler config payloads.
- Add authentication/authorization for endpoints if needed.
