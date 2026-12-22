package com.example.agile.dto;

import com.example.agile.entity.Status;

public class UserStoryResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String acceptanceCriteria;
    private int storyPoints;
    private int priority;
    private Status status;
    private Long backlogId;
    private Long epicId;

    public UserStoryResponseDTO() {}

    public UserStoryResponseDTO(
        Long id,
        String title,
        String description,
        String acceptanceCriteria,
        int storyPoints,
        int priority,
        Status status,
        Long backlogId,
        Long epicId
    ) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.acceptanceCriteria = acceptanceCriteria;
        this.storyPoints = storyPoints;
        this.priority = priority;
        this.status = status;
        this.backlogId = backlogId;
        this.epicId = epicId;
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getAcceptanceCriteria() {
        return acceptanceCriteria;
    }

    public int getStoryPoints() {
        return storyPoints;
    }

    public int getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public Long getBacklogId() {
        return backlogId;
    }

    public Long getEpicId() {
        return epicId;
    }

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAcceptanceCriteria(String acceptanceCriteria) {
        this.acceptanceCriteria = acceptanceCriteria;
    }

    public void setStoryPoints(int storyPoints) {
        this.storyPoints = storyPoints;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setBacklogId(Long backlogId) {
        this.backlogId = backlogId;
    }

    public void setEpicId(Long epicId) {
        this.epicId = epicId;
    }
}
