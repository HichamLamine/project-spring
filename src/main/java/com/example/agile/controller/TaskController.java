package com.example.agile.controller;

import com.example.agile.dto.CreateTaskRequestDTO;
import com.example.agile.dto.TaskResponseDTO;
import com.example.agile.dto.UpdateTaskRequestDTO;
import com.example.agile.entity.ProjectMember;
import com.example.agile.entity.Task;
import com.example.agile.service.TaskService;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user-stories")
public class TaskController {

    private TaskService taskService;

    TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/{userStoryId}/tasks")
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(
        @PathVariable("userStoryId") Long userStoryId
    ) {
        List<Task> tasks = taskService.getAll(userStoryId);

        List<TaskResponseDTO> response = new ArrayList<>();
        for (Task task : tasks) {
            response.add(toResponseDTO(task));
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{userStoryId}/tasks")
    public ResponseEntity<TaskResponseDTO> createTask(
        @PathVariable("userStoryId") Long userStoryId,
        @Valid @RequestBody CreateTaskRequestDTO request
    ) {
        Task task = taskService.createTask(userStoryId, request.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED).body(
            toResponseDTO(task)
        );
    }

    @GetMapping("/{userStoryId}/tasks/{taskId}")
    public ResponseEntity<TaskResponseDTO> getTask(
        @PathVariable("userStoryId") Long userStoryId,
        @PathVariable("taskId") Long taskId
    ) {
        Task task = taskService.getTask(userStoryId, taskId);
        return ResponseEntity.ok(toResponseDTO(task));
    }

    @PutMapping("/{userStoryId}/tasks/{taskId}")
    public ResponseEntity<TaskResponseDTO> updateTask(
        @PathVariable("userStoryId") Long userStoryId,
        @PathVariable("taskId") Long taskId,
        @RequestBody UpdateTaskRequestDTO request
    ) {
        Task task = taskService.updateTask(
            userStoryId,
            taskId,
            request.getTitle(),
            request.getStatus()
        );
        return ResponseEntity.ok(toResponseDTO(task));
    }

    @PutMapping("/{userStoryId}/tasks/{taskId}/assign/{userId}")
    public ResponseEntity<TaskResponseDTO> assignTask(
        @PathVariable("userStoryId") Long userStoryId,
        @PathVariable("taskId") Long taskId,
        @PathVariable("userId") Long userId
    ) {
        Task task = taskService.assignTask(userStoryId, taskId, userId);
        return ResponseEntity.ok(toResponseDTO(task));
    }

    @DeleteMapping("/{userStoryId}/tasks/{taskId}")
    public ResponseEntity<Void> deleteTask(
        @PathVariable("userStoryId") Long userStoryId,
        @PathVariable("taskId") Long taskId
    ) {
        taskService.deleteTask(userStoryId, taskId);
        return ResponseEntity.noContent().build();
    }

    private TaskResponseDTO toResponseDTO(Task task) {
        ProjectMember assignee = task.getAssignee();
        Long assigneeUserId =
            assignee == null ? null : assignee.getUser().getId();
        return new TaskResponseDTO(
            task.getId(),
            task.getTitle(),
            assigneeUserId,
            task.getStatus()
        );
    }
}
