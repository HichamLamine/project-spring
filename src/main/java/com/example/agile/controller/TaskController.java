package com.example.agile.controller;

import com.example.agile.dto.CreateTaskRequest;
import com.example.agile.entity.Task;
import com.example.agile.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    private TaskService taskService;

    TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/user-stories/{storyId}/tasks")
    public ResponseEntity<String> createTask(
        @PathVariable("storyId") Long storyId,
        @Valid @RequestBody CreateTaskRequest request
    ) {
        Task task = taskService.createTask(storyId, request.getTitle());

        return ResponseEntity.status(HttpStatus.CREATED).body(
            "Task created: " + task.getTitle()
        );
    }
}
