package com.example.agile.dto;

public class TaskResponseDTO {

    private final Long id;
    private final String title;

    public TaskResponseDTO(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}
