package com.timetracker.task_time_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TaskTimeTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskTimeTrackerApplication.class, args);
	}

}
