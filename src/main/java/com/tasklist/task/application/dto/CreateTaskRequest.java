package com.tasklist.task.application.dto;

import com.tasklist.task.domain.model.enums.Priority;

public record CreateTaskRequest(
    String title,
    String description,
    Priority prioritys
) { }
