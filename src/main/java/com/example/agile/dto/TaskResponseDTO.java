package com.example.agile.dto;

import com.example.agile.entity.Status;

public class TaskResponseDTO {

    private final Long id;
    private final String title;
    private final Long assigneeUserId;
    private final Status status;

    public TaskResponseDTO(Long id, String title, Long assigneeUserId, Status status) {
        this.id = id;
        this.title = title;
        this.assigneeUserId = assigneeUserId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Long getAssigneeUserId() {
        return assigneeUserId;
    }

    public Status getStatus() {
        return status;
    }
}
