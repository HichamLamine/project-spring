package com.example.agile.dto;

import jakarta.validation.constraints.NotBlank;

public class ProjectUpdateDTO {

    @NotBlank(message = "Le nom du projet est obligatoire")
    private String name;

    @NotBlank(message = "La description du projet est obligatoire")
    private String description;

    // getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
