package com.example.agile.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateTaskRequestDTO {

    @NotBlank(message = "title is required")
    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
