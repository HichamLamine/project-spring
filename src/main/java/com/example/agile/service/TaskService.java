package com.example.agile.service;

import com.example.agile.entity.*;
import com.example.agile.repository.TaskRepository;
import com.example.agile.repository.UserStoryRepository;
import org.springframework.stereotype.Service;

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
                new IllegalArgumentException("User story n'existe pas ")
            );
        Task task = new Task(title, userStory);
        return taskRep.save(task);
    }
}
