package com.example.agile.service;

import com.example.agile.entity.*;
import com.example.agile.repository.TaskRepository;
import com.example.agile.repository.UserStoryRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {

    private UserStoryRepository userStoryRep;
    private TaskRepository taskRep;

    public TaskService(
        UserStoryRepository userStoryRep,
        TaskRepository taskRep
    ) {
        this.userStoryRep = userStoryRep;
        this.taskRep = taskRep;
    }

    public Task createTask(Long userStoryId, String title) {
        UserStory userStory = userStoryRep
            .findById(userStoryId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User story not found: " + userStoryId
                )
            );
        Task task = new Task(title, userStory);
        return taskRep.save(task);
    }

    public Task getTask(Long userStoryId, Long taskId) {
        UserStory userStory = userStoryRep
            .findById(userStoryId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User story not found"
                )
            );
        Task task = taskRep
            .findById(taskId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Task not found"
                )
            );
        if (!userStory.getId().equals(task.getUserStory().getId())) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Task not found in this user story"
            );
        }
        return task;
    }

    public List<Task> getAll(Long userStoryId) {
        if (!userStoryRep.existsById(userStoryId)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "User story not found"
            );
        }
        return taskRep.findByUserStory_Id(userStoryId);
    }

    public Task updateTaskTitle(Long userStoryId, Long taskId, String title) {
        Task task = getTask(userStoryId, taskId);
        task.setTitle(title);
        return taskRep.save(task);
    }

    public void deleteTask(Long userStoryId, Long taskId) {
        Task task = getTask(userStoryId, taskId);
        taskRep.delete(task);
    }
}
