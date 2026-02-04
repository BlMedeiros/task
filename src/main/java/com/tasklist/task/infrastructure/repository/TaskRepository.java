package com.tasklist.task.infrastructure.repository;

import com.tasklist.task.application.dto.CreateTaskRequest;
import com.tasklist.task.domain.model.Task;
import org.springframework.data.repository.Repository;

public interface TaskRepository extends Repository<Task,Long> {

    void create(CreateTaskRequest request);


}
