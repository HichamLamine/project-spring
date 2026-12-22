package com.example.agile.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UserStoryCreateDTO {

    @NotBlank(message = "title is required")
    private String title;

    private String description;
    private String acceptanceCriteria;

    @Min(value = 0, message = "storyPoints must be positive")
    private int storyPoints;

    @Min(value = 0, message = "priority must be positive")
    private int priority;

    // optional: if null, the story goes to the default epic of the backlog
    private Long epicId;

    // getters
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

    public Long getEpicId() {
        return epicId;
    }

    // setters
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

    public void setEpicId(Long epicId) {
        this.epicId = epicId;
    }
}
