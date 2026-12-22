package com.example.agile.service;

import com.example.agile.entity.ProjectMember;
import com.example.agile.entity.Role;
import com.example.agile.entity.Status;
import com.example.agile.entity.Task;
import com.example.agile.entity.UserStory;
import com.example.agile.repository.ProjectMemberRepository;
import com.example.agile.repository.TaskRepository;
import com.example.agile.repository.UserStoryRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TaskService {

    private UserStoryRepository userStoryRep;
    private TaskRepository taskRep;
    private final ProjectMemberRepository projectMemberRep;

    public TaskService(
        UserStoryRepository userStoryRep,
        TaskRepository taskRep,
        ProjectMemberRepository projectMemberRep
    ) {
        this.userStoryRep = userStoryRep;
        this.taskRep = taskRep;
        this.projectMemberRep = projectMemberRep;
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

    @Transactional
    public Task updateTask(Long userStoryId, Long taskId, String title, Status status) {
        if (title == null && status == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Provide a title or a status"
            );
        }

        if (title != null && title.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Title must not be blank"
            );
        }

        Task task = getTask(userStoryId, taskId);
        if (title != null) {
            task.setTitle(title);
        }
        if (status != null) {
            task.setStatus(status);
        }
        return taskRep.save(task);
    }

    @Transactional
    public Task assignTask(Long userStoryId, Long taskId, Long userId) {
        Task task = getTask(userStoryId, taskId);
        Long backlogId = task.getUserStory().getProductBacklog().getId();

        ProjectMember member = projectMemberRep
            .findByProject_ProductBacklog_IdAndUser_Id(backlogId, userId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User is not a member of this project"
                )
            );

        if (member.getRole() != Role.DEVELOPER) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Only developers can be assigned to a task"
            );
        }

        task.setAssignee(member);
        return taskRep.save(task);
    }

    public void deleteTask(Long userStoryId, Long taskId) {
        Task task = getTask(userStoryId, taskId);
        taskRep.delete(task);
    }
}
