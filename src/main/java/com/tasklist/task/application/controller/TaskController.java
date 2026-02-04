package com.tasklist.task.application.controller;

import com.tasklist.task.application.dto.CreateTaskRequest;
import com.tasklist.task.domain.service.TaskService;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    public RequestEntity<Void> createTask(CreateTaskRequest request) {

    }
}
