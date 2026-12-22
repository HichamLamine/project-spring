package com.example.agile.dto;

import com.example.agile.entity.Status;
import jakarta.validation.constraints.NotNull;

public class UserStoryStatusDTO {

    @NotNull(message = "status is required")
    private Status status;

    // getters
    public Status getStatus() {
        return status;
    }

    // setters
    public void setStatus(Status status) {
        this.status = status;
    }
}
